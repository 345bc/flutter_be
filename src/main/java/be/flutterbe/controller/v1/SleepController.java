package be.flutterbe.controller.v1;

import be.flutterbe.dto.request.ApiResponse;
import be.flutterbe.dto.request.SleepRequest;
import be.flutterbe.dto.response.SleepResponse;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.service.SleepService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sleeps")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasAuthority('SCOPE_USER') or hasAuthority('SCOPE_ADMIN')")
public class SleepController {
    SleepService sleepService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<SleepResponse> createSleep(@Valid @RequestBody SleepRequest request) {
        return ApiResponse.<SleepResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("Sleep logged successfully")
                .data(sleepService.createSleep(request))
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<SleepResponse> updateSleep(@PathVariable Integer id, @Valid @RequestBody SleepRequest request) {
        return ApiResponse.<SleepResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("Sleep updated successfully")
                .data(sleepService.updateSleep(id, request))
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<SleepResponse> getSleep(@PathVariable Integer id) {
        return ApiResponse.<SleepResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(sleepService.getSleep(id))
                .build();
    }

    @GetMapping
    public ApiResponse<List<SleepResponse>> getAllSleeps() {
        return ApiResponse.<List<SleepResponse>>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(sleepService.getAllSleeps())
                .build();
    }

    @GetMapping("/user/{userId}")
    public ApiResponse<List<SleepResponse>> getSleepsByUser(@PathVariable Integer userId) {
        return ApiResponse.<List<SleepResponse>>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(sleepService.getSleepsByUser(userId))
                .build();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSleep(@PathVariable Integer id) {
        sleepService.deleteSleep(id);
    }
}
