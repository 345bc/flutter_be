package be.flutterbe.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FoodResponse {
    private Integer id;
    private String name;
    private Integer calories;
    private Double protein;
    private Double carbs;
    private Double fat;
}
