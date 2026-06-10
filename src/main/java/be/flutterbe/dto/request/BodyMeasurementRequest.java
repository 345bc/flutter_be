package be.flutterbe.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BodyMeasurementRequest {
    @NotNull(message = "User ID is required")
    private Integer userId;

    @NotBlank(message = "Date is required")
    private String date;

    private Double weight;
    private Double bodyFatPercentage;
    private String bloodPressure;
    private Double bloodGlucose;
    private Integer heartRate;
}
