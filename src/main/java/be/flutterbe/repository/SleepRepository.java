package be.flutterbe.repository;

import be.flutterbe.model.Sleep;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SleepRepository extends JpaRepository<Sleep, Integer> {
    List<Sleep> findByUserId(Integer userId);
}
