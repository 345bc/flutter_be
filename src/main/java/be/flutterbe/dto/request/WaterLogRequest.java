package be.flutterbe.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WaterLogRequest {
    @NotNull(message = "User ID is required")
    private Integer userId;

    @NotBlank(message = "Date is required")
    private String date;

    @NotNull(message = "Amount is required")
    private Integer amount;
}
