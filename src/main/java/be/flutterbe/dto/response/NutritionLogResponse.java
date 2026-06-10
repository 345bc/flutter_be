package be.flutterbe.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NutritionLogResponse {
    private Integer id;
    private Integer userId;
    private String date;
    private String mealType;
    private FoodResponse food;
    private Double quantity;
}
