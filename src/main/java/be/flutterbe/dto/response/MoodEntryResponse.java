package be.flutterbe.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MoodEntryResponse {
    private Integer id;
    private Integer userId;
    private String date;
    private Integer moodScore;
    private String notes;
}
