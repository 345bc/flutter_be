package be.flutterbe.controller.v1;

import be.flutterbe.dto.request.ApiResponse;
import be.flutterbe.dto.request.WaterLogRequest;
import be.flutterbe.dto.response.WaterLogResponse;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.service.WaterLogService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/water-logs")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasAuthority('SCOPE_USER') or hasAuthority('SCOPE_ADMIN')")
public class WaterLogController {
    WaterLogService waterLogService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<WaterLogResponse> createWaterLog(@Valid @RequestBody WaterLogRequest request) {
        return ApiResponse.<WaterLogResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("Water logged successfully")
                .data(waterLogService.createWaterLog(request))
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<WaterLogResponse> updateWaterLog(@PathVariable Integer id, @Valid @RequestBody WaterLogRequest request) {
        return ApiResponse.<WaterLogResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("Water log updated successfully")
                .data(waterLogService.updateWaterLog(id, request))
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<WaterLogResponse> getWaterLog(@PathVariable Integer id) {
        return ApiResponse.<WaterLogResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(waterLogService.getWaterLog(id))
                .build();
    }

    @GetMapping("/user/{userId}")
    public ApiResponse<List<WaterLogResponse>> getWaterLogsByUser(@PathVariable Integer userId) {
        return ApiResponse.<List<WaterLogResponse>>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(waterLogService.getWaterLogsByUser(userId))
                .build();
    }

    @GetMapping("/user/{userId}/today")
    public ApiResponse<Integer> getTodayTotalWater(@PathVariable Integer userId) {
        return ApiResponse.<Integer>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(waterLogService.getTodayTotalWater(userId))
                .build();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteWaterLog(@PathVariable Integer id) {
        waterLogService.deleteWaterLog(id);
    }
}
