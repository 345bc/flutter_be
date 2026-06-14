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
    @Column(name = "full_name", length = 50, nullable = false)
    String fullName;
    @Column(name = "age")
    Integer age;
    @Column(name = "blood_type",length = 5)

    String bloodType;
    @Column(name = "weight")
@Nationalized
    Double weight;
    @Column(name = "gender")

    String gender;
    @Column(name = "height", length = 5)

    Double height;
    @Column(name = "dateofbirth")

    LocalDate birthDate;
    @Column(name = "avatar", length = 255)
    String avatar;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false,unique = true)
    User user;

}
