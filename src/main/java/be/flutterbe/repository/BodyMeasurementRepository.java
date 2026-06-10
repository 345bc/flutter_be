package be.flutterbe.repository;

import be.flutterbe.model.BodyMeasurement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BodyMeasurementRepository extends JpaRepository<BodyMeasurement, Integer> {
    List<BodyMeasurement> findByUserId(Integer userId);
}
