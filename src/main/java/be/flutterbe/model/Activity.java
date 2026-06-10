package be.flutterbe.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "activities")
public class Activity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "activity_id")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @Column(name = "date", nullable = false)
    private String date;

    @Builder.Default
    @Column(name = "steps")
    private Integer steps = 0;

    @Builder.Default
    @Column(name = "distance")
    private Double distance = 0.0;

    @Builder.Default
    @Column(name = "calories_burned")
    private Integer caloriesBurned = 0;

    @Column(name = "source")
    private String source;
}
