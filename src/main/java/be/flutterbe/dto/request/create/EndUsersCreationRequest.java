package be.flutterbe.dto.request.create;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EndUsersCreationRequest {
    @NotNull(message = "User ID is required")
    private Integer userId;

    @NotBlank(message = "Full name is required")
    private String fullName;

    @NotNull(message = "Age is required")
    private Integer age;

    @NotBlank(message = "Blood type is required")
    private String bloodType;

    @NotNull(message = "Weight is required")
    private Double weight;

    @NotBlank(message = "Gender is required")
    private String gender;

    @NotNull(message = "Height is required")
    private Double height;

    @NotNull(message = "Birth date is required")
    private LocalDate birthDate;

    private String avatar;
}
