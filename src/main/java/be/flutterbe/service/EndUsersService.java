package be.flutterbe.service;

import be.flutterbe.dto.request.create.EndUsersCreationRequest;
import be.flutterbe.dto.request.patch.EndUsersPatchRequest;
import be.flutterbe.dto.request.update.EndUsersUpdateRequest;
import be.flutterbe.dto.response.EndUsersResponse;
import be.flutterbe.exception.AppException;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.mapper.EndUsersMapper;
import be.flutterbe.model.EndUsers;
import be.flutterbe.model.User;
import be.flutterbe.repository.EndUsersRepository;
import be.flutterbe.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class EndUsersService {
    EndUsersRepository endUsersRepository;
    EndUsersMapper endUsersMapper;
    UserRepository userRepository;

    public EndUsersResponse createEndUsers(EndUsersCreationRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        EndUsers endUsers = endUsersMapper.toEndUsers(request);
        endUsers.setUser(user);

        return endUsersMapper.toEndUsersResponse(endUsersRepository.save(endUsers));
    }

    public EndUsersResponse updateEndUsers(Integer id, EndUsersUpdateRequest request) {
        EndUsers endUsers = endUsersRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("EndUsers not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        endUsersMapper.updateEndUsers(endUsers, request);
        endUsers.setUser(user);

        return endUsersMapper.toEndUsersResponse(endUsersRepository.save(endUsers));
    }

    public EndUsersResponse patchEndUsers(Integer id, EndUsersPatchRequest request) {
        EndUsers endUsers = endUsersRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("EndUsers not found"));

        endUsersMapper.patchEndUsers(endUsers, request);

        if (request.getUserId() != null) {
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
            endUsers.setUser(user);
        }

        return endUsersMapper.toEndUsersResponse(endUsersRepository.save(endUsers));
    }

    /**
     * Patch (or create) the EndUsers profile by the parent User's ID.
     * This is the preferred endpoint for the mobile client because the client
     * only reliably knows the user_id, not the auto-generated end_user.id.
     */
    public EndUsersResponse patchEndUsersByUserId(Integer userId, EndUsersPatchRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        List<EndUsers> existing = endUsersRepository.findByUserId(userId);
        EndUsers endUsers;
        if (existing.isEmpty()) {
            // No profile yet — create a new one
            endUsers = new EndUsers();
            endUsers.setUser(user);
        } else {
            endUsers = existing.get(0);
        }

        endUsersMapper.patchEndUsers(endUsers, request);
        endUsers.setUser(user); // always keep the FK in sync

        return endUsersMapper.toEndUsersResponse(endUsersRepository.save(endUsers));
    }

    public EndUsersResponse getEndUsers(Integer id) {
        EndUsers endUsers = endUsersRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("EndUsers not found"));
        return endUsersMapper.toEndUsersResponse(endUsers);
    }

    public List<EndUsersResponse> getAllEndUsers() {
        return endUsersMapper.toEndUsersResponseList(endUsersRepository.findAll());
    }

    public EndUsersResponse getEndUsersByUser(Integer userId) {
        List<EndUsers> list = endUsersRepository.findByUserId(userId);
        if (list.isEmpty()) {
            return null;
        }
        return endUsersMapper.toEndUsersResponse(list.get(0));
    }

    public void deleteEndUsers(Integer id) {
        endUsersRepository.deleteById(id);
    }
}
