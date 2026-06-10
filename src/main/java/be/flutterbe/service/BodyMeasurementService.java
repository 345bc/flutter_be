package be.flutterbe.service;

import be.flutterbe.dto.request.BodyMeasurementRequest;
import be.flutterbe.dto.response.BodyMeasurementResponse;
import be.flutterbe.exception.AppException;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.mapper.BodyMeasurementMapper;
import be.flutterbe.model.BodyMeasurement;
import be.flutterbe.model.User;
import be.flutterbe.repository.BodyMeasurementRepository;
import be.flutterbe.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BodyMeasurementService {
    BodyMeasurementRepository bodyMeasurementRepository;
    BodyMeasurementMapper bodyMeasurementMapper;
    UserRepository userRepository;

    public BodyMeasurementResponse createBodyMeasurement(BodyMeasurementRequest request) {
        if (request.getDate() != null) {
            try {
                java.time.LocalDate logDate = java.time.LocalDate.parse(request.getDate());
                if (logDate.isAfter(java.time.LocalDate.now())) {
                    throw new AppException(ErrorCode.FUTURE_DATE);
                }
            } catch (java.time.format.DateTimeParseException e) {
                // ignore
            }
        }

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        BodyMeasurement measurement = bodyMeasurementMapper.toBodyMeasurement(request);
        measurement.setUser(user);

        return bodyMeasurementMapper.toBodyMeasurementResponse(bodyMeasurementRepository.save(measurement));
    }

    public BodyMeasurementResponse updateBodyMeasurement(Integer id, BodyMeasurementRequest request) {
        if (request.getDate() != null) {
            try {
                java.time.LocalDate logDate = java.time.LocalDate.parse(request.getDate());
                if (logDate.isAfter(java.time.LocalDate.now())) {
                    throw new AppException(ErrorCode.FUTURE_DATE);
                }
            } catch (java.time.format.DateTimeParseException e) {
                // ignore
            }
        }

        BodyMeasurement measurement = bodyMeasurementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("BodyMeasurement not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        bodyMeasurementMapper.updateBodyMeasurement(measurement, request);
        measurement.setUser(user);

        return bodyMeasurementMapper.toBodyMeasurementResponse(bodyMeasurementRepository.save(measurement));
    }

    public BodyMeasurementResponse getBodyMeasurement(Integer id) {
        BodyMeasurement measurement = bodyMeasurementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("BodyMeasurement not found"));
        return bodyMeasurementMapper.toBodyMeasurementResponse(measurement);
    }

    public List<BodyMeasurementResponse> getAllBodyMeasurements() {
        return bodyMeasurementMapper.toBodyMeasurementResponseList(bodyMeasurementRepository.findAll());
    }

    public List<BodyMeasurementResponse> getBodyMeasurementsByUser(Integer userId) {
        return bodyMeasurementMapper.toBodyMeasurementResponseList(bodyMeasurementRepository.findByUserId(userId));
    }

    public void deleteBodyMeasurement(Integer id) {
        bodyMeasurementRepository.deleteById(id);
    }
}
