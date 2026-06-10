package be.flutterbe.controller.v1;

import be.flutterbe.dto.request.ApiResponse;
import be.flutterbe.dto.request.BodyMeasurementRequest;
import be.flutterbe.dto.response.BodyMeasurementResponse;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.service.BodyMeasurementService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/body-measurements")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasAuthority('SCOPE_USER') or hasAuthority('SCOPE_ADMIN')")
public class BodyMeasurementController {
    BodyMeasurementService bodyMeasurementService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<BodyMeasurementResponse> createBodyMeasurement(@Valid @RequestBody BodyMeasurementRequest request) {
        return ApiResponse.<BodyMeasurementResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("Body measurement logged successfully")
                .data(bodyMeasurementService.createBodyMeasurement(request))
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<BodyMeasurementResponse> updateBodyMeasurement(@PathVariable Integer id, @Valid @RequestBody BodyMeasurementRequest request) {
        return ApiResponse.<BodyMeasurementResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("Body measurement updated successfully")
                .data(bodyMeasurementService.updateBodyMeasurement(id, request))
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<BodyMeasurementResponse> getBodyMeasurement(@PathVariable Integer id) {
        return ApiResponse.<BodyMeasurementResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(bodyMeasurementService.getBodyMeasurement(id))
                .build();
    }

    @GetMapping
    public ApiResponse<List<BodyMeasurementResponse>> getAllBodyMeasurements() {
        return ApiResponse.<List<BodyMeasurementResponse>>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(bodyMeasurementService.getAllBodyMeasurements())
                .build();
    }

    @GetMapping("/user/{userId}")
    public ApiResponse<List<BodyMeasurementResponse>> getBodyMeasurementsByUser(@PathVariable Integer userId) {
        return ApiResponse.<List<BodyMeasurementResponse>>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(bodyMeasurementService.getBodyMeasurementsByUser(userId))
                .build();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBodyMeasurement(@PathVariable Integer id) {
        bodyMeasurementService.deleteBodyMeasurement(id);
    }
}
