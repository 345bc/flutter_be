package be.flutterbe.dto.response;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EndUsersResponse {
    private Integer id;
    UserResponse user;
    private String fullName;
    private Integer age;
    private String bloodType;
    private Double weight;
    private String gender;
    private Double height;
    private LocalDate birthDate;
    private String avatar;
}
