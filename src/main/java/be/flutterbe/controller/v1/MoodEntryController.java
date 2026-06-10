package be.flutterbe.controller.v1;

import be.flutterbe.dto.request.ApiResponse;
import be.flutterbe.dto.request.MoodEntryRequest;
import be.flutterbe.dto.response.MoodEntryResponse;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.service.MoodEntryService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mood-entries")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasAuthority('SCOPE_USER') or hasAuthority('SCOPE_ADMIN')")
public class MoodEntryController {
    MoodEntryService moodEntryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<MoodEntryResponse> createMoodEntry(@Valid @RequestBody MoodEntryRequest request) {
        return ApiResponse.<MoodEntryResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("Mood entry recorded successfully")
                .data(moodEntryService.createMoodEntry(request))
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<MoodEntryResponse> updateMoodEntry(@PathVariable Integer id, @Valid @RequestBody MoodEntryRequest request) {
        return ApiResponse.<MoodEntryResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("Mood entry updated successfully")
                .data(moodEntryService.updateMoodEntry(id, request))
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<MoodEntryResponse> getMoodEntry(@PathVariable Integer id) {
        return ApiResponse.<MoodEntryResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(moodEntryService.getMoodEntry(id))
                .build();
    }

    @GetMapping
    public ApiResponse<List<MoodEntryResponse>> getAllMoodEntries() {
        return ApiResponse.<List<MoodEntryResponse>>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(moodEntryService.getAllMoodEntries())
                .build();
    }

    @GetMapping("/user/{userId}")
    public ApiResponse<List<MoodEntryResponse>> getMoodEntriesByUser(@PathVariable Integer userId) {
        return ApiResponse.<List<MoodEntryResponse>>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(moodEntryService.getMoodEntriesByUser(userId))
                .build();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMoodEntry(@PathVariable Integer id) {
        moodEntryService.deleteMoodEntry(id);
    }
}
