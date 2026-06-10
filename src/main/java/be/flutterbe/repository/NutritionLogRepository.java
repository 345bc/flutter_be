package be.flutterbe.repository;

import be.flutterbe.model.NutritionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NutritionLogRepository extends JpaRepository<NutritionLog, Integer> {
    List<NutritionLog> findByUserId(Integer userId);
    List<NutritionLog> findByUserIdAndDate(Integer userId, String date);
}
