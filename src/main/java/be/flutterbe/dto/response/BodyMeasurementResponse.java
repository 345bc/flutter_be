package be.flutterbe.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BodyMeasurementResponse {
    private Integer id;
    private Integer userId;
    private String date;
    private Double weight;
    private Double bodyFatPercentage;
    private String bloodPressure;
    private Double bloodGlucose;
    private Integer heartRate;
}
