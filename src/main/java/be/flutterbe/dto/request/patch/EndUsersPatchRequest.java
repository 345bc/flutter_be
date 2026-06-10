package be.flutterbe.dto.request.patch;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EndUsersPatchRequest {
    private Integer userId;
    private String fullName;
    private Integer age;
    private String bloodType;
    private Double weight;
    private String gender;
    private Double height;
    private LocalDate birthDate;
    private String avatar;
}
