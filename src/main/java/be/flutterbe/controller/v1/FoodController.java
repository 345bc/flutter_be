package be.flutterbe.controller.v1;

import be.flutterbe.dto.request.ApiResponse;
import be.flutterbe.dto.request.FoodRequest;
import be.flutterbe.dto.response.FoodResponse;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.service.FoodService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/foods")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasAuthority('SCOPE_USER') or hasAuthority('SCOPE_ADMIN')")
public class FoodController {
    FoodService foodService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<FoodResponse> createFood(@Valid @RequestBody FoodRequest request) {
        return ApiResponse.<FoodResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("Food created successfully")
                .data(foodService.createFood(request))
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<FoodResponse> updateFood(@PathVariable Integer id, @Valid @RequestBody FoodRequest request) {
        return ApiResponse.<FoodResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message("Food updated successfully")
                .data(foodService.updateFood(id, request))
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<FoodResponse> getFood(@PathVariable Integer id) {
        return ApiResponse.<FoodResponse>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(foodService.getFood(id))
                .build();
    }

    @GetMapping
    public ApiResponse<List<FoodResponse>> getAllFoods() {
        return ApiResponse.<List<FoodResponse>>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(foodService.getAllFoods())
                .build();
    }

    @GetMapping("/search")
    public ApiResponse<List<FoodResponse>> searchFoods(@RequestParam String name) {
        return ApiResponse.<List<FoodResponse>>builder()
                .code(ErrorCode.SUCCESS.getCode())
                .message(ErrorCode.SUCCESS.getMessage())
                .data(foodService.searchFoods(name))
                .build();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFood(@PathVariable Integer id) {
        foodService.deleteFood(id);
    }
}
