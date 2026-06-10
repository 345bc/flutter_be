package be.flutterbe.model;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Nationalized;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "end_user")
public class EndUsers {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Nationalized
    @Column(unique = true, name = "full_name", length = 50, nullable = false)
    String fullName;
    @Column(unique = true, name = "age",  nullable = false)
    Integer age;
    @Column(unique = true, name = "blood_type",length = 5,  nullable = false)

    String bloodType;
    @Column(unique = true, name = "weight",  nullable = false)
@Nationalized
    Double weight;
    @Column(unique = true, name = "gender",  nullable = false)

    String gender;
    @Column(unique = true, name = "height", length = 5, nullable = false)

    Double height;
    @Column(unique = true, name = "dateofbirth",  nullable = false)

    LocalDate birthDate;
    @Column(name = "avatar", length = 255)
    String avatar;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false,unique = true)
    User user;

}
