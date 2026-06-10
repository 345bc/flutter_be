package be.flutterbe.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActivityResponse {
    private Integer id;
    private Integer userId;
    private String date;
    private Integer steps;
    private Double distance;
    private Integer caloriesBurned;
    private String source;
}
