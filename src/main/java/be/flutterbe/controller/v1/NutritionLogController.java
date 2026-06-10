package be.flutterbe.controller.v1;

import be.flutterbe.dto.request.ApiResponse;
import be.flutterbe.dto.request.NutritionLogRequest;
import be.flutterbe.dto.response.NutritionLogResponse;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.service.NutritionLogService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/nutrition-logs")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasAuthority('SCOPE_USER') or hasAuthority('SCOPE_ADMIN')")
public class NutritionLogController {
    NutritionLogService nutritionLogService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<NutritionLogResponse> createNutritionLog(@Valid @RequestBody NutritionLogRequest request) {
        return ApiResponse.<NutritionLogResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("Nutrition log recorded successfully")
                .data(nutritionLogService.createNutritionLog(request))
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<NutritionLogResponse> updateNutritionLog(@PathVariable Integer id, @Valid @RequestBody NutritionLogRequest request) {
        return ApiResponse.<NutritionLogResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("Nutrition log updated successfully")
                .data(nutritionLogService.updateNutritionLog(id, request))
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<NutritionLogResponse> getNutritionLog(@PathVariable Integer id) {
        return ApiResponse.<NutritionLogResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(nutritionLogService.getNutritionLog(id))
                .build();
    }

    @GetMapping
    public ApiResponse<List<NutritionLogResponse>> getAllNutritionLogs() {
        return ApiResponse.<List<NutritionLogResponse>>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(nutritionLogService.getAllNutritionLogs())
                .build();
    }

    @GetMapping("/user/{userId}")
    public ApiResponse<List<NutritionLogResponse>> getNutritionLogsByUser(
            @PathVariable Integer userId,
            @RequestParam(required = false) String date) {
        List<NutritionLogResponse> logs = (date != null && !date.isEmpty())
                ? nutritionLogService.getNutritionLogsByUserAndDate(userId, date)
                : nutritionLogService.getNutritionLogsByUser(userId);
        return ApiResponse.<List<NutritionLogResponse>>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(logs)
                .build();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteNutritionLog(@PathVariable Integer id) {
        nutritionLogService.deleteNutritionLog(id);
    }
}
