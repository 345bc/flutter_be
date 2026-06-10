package be.flutterbe.dto.request.update;

import be.flutterbe.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserUpdateRequest {
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    private String name;
    private String dateOfBirth;
    private String gender;
    private Double height;
    private Double weight;
    private String bloodType;
    private String passwordHash;
    private Set<Role> roles;
}
