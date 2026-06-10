package be.flutterbe.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReminderRequest {
    @NotNull(message = "User ID is required")
    private Integer userId;

    @NotBlank(message = "Type is required")
    private String type;

    @NotBlank(message = "Time is required")
    private String time;

    @NotNull(message = "isEnabled is required")
    @JsonProperty("isEnabled")
    private Boolean enabled;
}
