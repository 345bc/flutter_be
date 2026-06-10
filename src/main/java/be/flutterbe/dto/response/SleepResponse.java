package be.flutterbe.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SleepResponse {
    private Integer id;
    private Integer userId;
    private String date;
    private String startTime;
    private String endTime;
    private Integer duration;
    private Integer qualityScore;
}
