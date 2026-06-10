package be.flutterbe.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WaterLogResponse {
    private Integer id;
    private Integer userId;
    private String date;
    private Integer amount;
}
