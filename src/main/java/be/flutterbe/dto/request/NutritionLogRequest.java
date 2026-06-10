package be.flutterbe.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NutritionLogRequest {
    @NotNull(message = "User ID is required")
    private Integer userId;

    @NotBlank(message = "Date is required")
    private String date;

    @NotBlank(message = "Meal type is required")
    private String mealType;

    @NotNull(message = "Food ID is required")
    private Integer foodId;

    @NotNull(message = "Quantity is required")
    private Double quantity;
}
