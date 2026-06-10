package be.flutterbe.controller.v1;

import be.flutterbe.dto.request.ApiResponse;
import be.flutterbe.dto.response.WeeklyAnalysisResponse;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.service.WeeklyAnalysisService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasAuthority('SCOPE_USER') or hasAuthority('SCOPE_ADMIN')")
public class WeeklyAnalysisController {
    WeeklyAnalysisService weeklyAnalysisService;

    @GetMapping("/{userId}/weekly-analysis")
    public ApiResponse<WeeklyAnalysisResponse> getWeeklyAnalysis(@PathVariable Integer userId) {
        return ApiResponse.<WeeklyAnalysisResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(weeklyAnalysisService.getWeeklyAnalysis(userId))
                .build();
    }
}
