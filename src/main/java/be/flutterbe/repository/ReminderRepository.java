package be.flutterbe.repository;

import be.flutterbe.model.Reminder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReminderRepository extends JpaRepository<Reminder, Integer> {
    List<Reminder> findByUserId(Integer userId);
    Optional<Reminder> findByUserIdAndType(Integer userId, String type);
}
