package be.flutterbe.controller.v1;

import be.flutterbe.dto.request.ApiResponse;
import be.flutterbe.dto.request.AuthenticationRequest;
import be.flutterbe.dto.request.IntrospecRequest;
import be.flutterbe.dto.response.AuthenticationResponse;
import be.flutterbe.dto.response.IntrospecResponse;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.service.AuthenticationService;
import com.nimbusds.jose.JOSEException;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationController {
    AuthenticationService authenticationService;

    @PostMapping("/sign-in")
    public ApiResponse<AuthenticationResponse> token(@Valid @RequestBody AuthenticationRequest request) {
        var authResponse = authenticationService.authenticate(request);

        return ApiResponse.<AuthenticationResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("Authentication successful")
                .data(authResponse)
                .build();
    }

    @PostMapping("/admin/sign-in")
    public ApiResponse<AuthenticationResponse> adminAuthenticate(@Valid @RequestBody AuthenticationRequest request) {
        var authResponse = authenticationService.adminAuthenticate(request);
        return ApiResponse.<AuthenticationResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(authResponse)
                .build();
    }

    @PostMapping("/introspec")
    public ResponseEntity<ApiResponse<IntrospecResponse>> introspec(@RequestBody IntrospecRequest request)
            throws JOSEException, ParseException {
        var object = authenticationService.introspecResponse(request);

        return ResponseEntity.ok(ApiResponse.<IntrospecResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(object)
                .build()
        );
    }
}
