package be.flutterbe.controller.v1;

import be.flutterbe.dto.request.ApiResponse;
import be.flutterbe.dto.request.ActivityRequest;
import be.flutterbe.dto.response.ActivityResponse;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.service.ActivityService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/activities")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasAuthority('SCOPE_USER') or hasAuthority('SCOPE_ADMIN')")
public class ActivityController {
    ActivityService activityService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ActivityResponse> createActivity(@Valid @RequestBody ActivityRequest request) {
        return ApiResponse.<ActivityResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("Activity logged successfully")
                .data(activityService.createActivity(request))
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<ActivityResponse> updateActivity(@PathVariable Integer id, @Valid @RequestBody ActivityRequest request) {
        return ApiResponse.<ActivityResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("Activity updated successfully")
                .data(activityService.updateActivity(id, request))
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<ActivityResponse> getActivity(@PathVariable Integer id) {
        return ApiResponse.<ActivityResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(activityService.getActivity(id))
                .build();
    }

    @GetMapping
    public ApiResponse<List<ActivityResponse>> getAllActivities() {
        return ApiResponse.<List<ActivityResponse>>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(activityService.getAllActivities())
                .build();
    }

    @GetMapping("/user/{userId}")
    public ApiResponse<List<ActivityResponse>> getActivitiesByUser(@PathVariable Integer userId) {
        return ApiResponse.<List<ActivityResponse>>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(activityService.getActivitiesByUser(userId))
                .build();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteActivity(@PathVariable Integer id) {
        activityService.deleteActivity(id);
    }
}
