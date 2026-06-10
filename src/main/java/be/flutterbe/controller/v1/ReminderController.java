package be.flutterbe.controller.v1;

import be.flutterbe.dto.request.ApiResponse;
import be.flutterbe.dto.request.ReminderRequest;
import be.flutterbe.dto.response.ReminderResponse;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.service.ReminderService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reminders")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasAuthority('SCOPE_USER') or hasAuthority('SCOPE_ADMIN')")
public class ReminderController {
    ReminderService reminderService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ReminderResponse> createOrUpdateReminder(@Valid @RequestBody ReminderRequest request) {
        return ApiResponse.<ReminderResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("Reminder saved successfully")
                .data(reminderService.createOrUpdateReminder(request))
                .build();
    }

    @GetMapping("/user/{userId}")
    public ApiResponse<List<ReminderResponse>> getRemindersByUser(@PathVariable Integer userId) {
        return ApiResponse.<List<ReminderResponse>>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(reminderService.getRemindersByUser(userId))
                .build();
    }
}
