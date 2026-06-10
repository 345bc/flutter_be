package be.flutterbe.repository;

import be.flutterbe.model.MoodEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MoodEntryRepository extends JpaRepository<MoodEntry, Integer> {
    List<MoodEntry> findByUserId(Integer userId);
}
