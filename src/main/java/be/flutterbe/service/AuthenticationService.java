package be.flutterbe.service;

import be.flutterbe.dto.request.AuthenticationRequest;
import be.flutterbe.dto.request.IntrospecRequest;
import be.flutterbe.dto.response.AuthenticationResponse;
import be.flutterbe.dto.response.IntrospecResponse;
import be.flutterbe.dto.response.UserResponse;
import be.flutterbe.enums.Role;
import be.flutterbe.exception.AppException;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.mapper.UserMapper;
import be.flutterbe.model.User;
import be.flutterbe.repository.UserRepository;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationService {
    UserRepository userRepository;
    PasswordEncoder passwordEncoder;
    UserMapper userMapper;


    @NonFinal
    @Value("${jwt.secret}")
    String FINAL_KEY;

    public IntrospecResponse introspecResponse(IntrospecRequest request) throws JOSEException, ParseException {
        var token = request.getToken();
        JWSVerifier verifier = new MACVerifier(FINAL_KEY.getBytes());

        SignedJWT signjwt = SignedJWT.parse(token);
        Date expirationDate = signjwt.getJWTClaimsSet().getExpirationTime();
        var verified = signjwt.verify(verifier);
        return IntrospecResponse.builder().valid(verified && expirationDate.after(new Date())).build();
    }

    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        var user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new AppException(ErrorCode.INVALID_CREDENTIALS));

        boolean authenticated = passwordEncoder.matches(
                request.getPassword(),
                user.getPasswordHash()
        );


        if (!authenticated)
            throw new AppException(ErrorCode.INVALID_CREDENTIALS);

        UserResponse userResponse = userMapper.toUserResponse(user);


        var token = generateToken(user);
        return AuthenticationResponse.builder()
                .authenticated(true)
                .token(token)
                .user(userResponse)
                .build();
    }

    public AuthenticationResponse adminAuthenticate(AuthenticationRequest request) {
        var user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        boolean authenticated = passwordEncoder.matches(
                request.getPassword(),
                user.getPasswordHash()
        );
        if (!authenticated)
            throw new AppException(ErrorCode.UNAUTHENTICATED);

        if (!user.hasRole(Role.ADMIN)) {
            throw new AppException(ErrorCode.UNAUTHORIZED);
        }

        var token = generateToken(user);
        return AuthenticationResponse.builder()
                .authenticated(true)
                .token(token)
                .build();
    }

    String generateToken(User user) {
        JWSHeader header = new JWSHeader(JWSAlgorithm.HS512);
        Set<String> roleNames = user.getRoles().stream()
                .map(role -> role.getName())
                .collect(Collectors.toSet());
        JWTClaimsSet jwtClaimsSet = new JWTClaimsSet.Builder()
                .subject(user.getEmail())
                .issuer("healthtracker.com")
                .issueTime(new Date())
                .claim("scope", roleNames)
                .expirationTime(new Date(Instant.now().plus(1, ChronoUnit.DAYS).toEpochMilli()))
                .build();

        Payload payload = new Payload(jwtClaimsSet.toJSONObject());
        JWSObject jwsObject = new JWSObject(header, payload);
        try {
            jwsObject.sign(new MACSigner(FINAL_KEY.getBytes()));
            return jwsObject.serialize();
        } catch (JOSEException e) {
            log.error("Cannot generate token");
            throw new RuntimeException(e);
        }
    }
}
