package be.flutterbe.repository;

import be.flutterbe.model.WaterLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WaterLogRepository extends JpaRepository<WaterLog, Integer> {
    List<WaterLog> findByUserId(Integer userId);
    List<WaterLog> findByUserIdAndDate(Integer userId, String date);
}
