package be.flutterbe.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FoodRequest {
    @NotBlank(message = "Food name is required")
    private String name;

    @NotNull(message = "Calories are required")
    private Integer calories;

    @NotNull(message = "Protein is required")
    private Double protein;

    @NotNull(message = "Carbs are required")
    private Double carbs;

    @NotNull(message = "Fat is required")
    private Double fat;
}
