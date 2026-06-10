package be.flutterbe.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReminderResponse {
    private Integer id;
    private Integer userId;
    private String type;
    private String time;

    @JsonProperty("isEnabled")
    private Boolean enabled;
}
