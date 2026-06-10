package be.flutterbe.controller.v1;

import be.flutterbe.dto.request.ApiResponse;
import be.flutterbe.dto.request.create.EndUsersCreationRequest;
import be.flutterbe.dto.request.patch.EndUsersPatchRequest;
import be.flutterbe.dto.request.update.EndUsersUpdateRequest;
import be.flutterbe.dto.response.EndUsersResponse;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.service.EndUsersService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/end-users")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasAuthority('SCOPE_USER') or hasAuthority('SCOPE_ADMIN')")
public class EndUsersController {
    EndUsersService endUsersService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<EndUsersResponse> createEndUsers(@Valid @RequestBody EndUsersCreationRequest request) {
        return ApiResponse.<EndUsersResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("End user profile logged successfully")
                .data(endUsersService.createEndUsers(request))
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<EndUsersResponse> updateEndUsers(@PathVariable Integer id, @Valid @RequestBody EndUsersUpdateRequest request) {
        return ApiResponse.<EndUsersResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("End user profile updated successfully")
                .data(endUsersService.updateEndUsers(id, request))
                .build();
    }

    @PatchMapping("/{id}")
    public ApiResponse<EndUsersResponse> patchEndUsers(@PathVariable Integer id, @Valid @RequestBody EndUsersPatchRequest request) {
        return ApiResponse.<EndUsersResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("End user profile patched successfully")
                .data(endUsersService.patchEndUsers(id, request))
                .build();
    }

    @PatchMapping("/user/{userId}")
    public ApiResponse<EndUsersResponse> patchEndUsersByUserId(@PathVariable Integer userId, @Valid @RequestBody EndUsersPatchRequest request) {
        return ApiResponse.<EndUsersResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("End user profile patched successfully")
                .data(endUsersService.patchEndUsersByUserId(userId, request))
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<EndUsersResponse> getEndUsers(@PathVariable Integer id) {
        return ApiResponse.<EndUsersResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(endUsersService.getEndUsers(id))
                .build();
    }

    @GetMapping
    public ApiResponse<List<EndUsersResponse>> getAllEndUsers() {
        return ApiResponse.<List<EndUsersResponse>>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(endUsersService.getAllEndUsers())
                .build();
    }

    @GetMapping("/user/{userId}")
    public ApiResponse<EndUsersResponse> getEndUsersByUser(@PathVariable Integer userId) {
        return ApiResponse.<EndUsersResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(endUsersService.getEndUsersByUser(userId))
                .build();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEndUsers(@PathVariable Integer id) {
        endUsersService.deleteEndUsers(id);
    }
}
