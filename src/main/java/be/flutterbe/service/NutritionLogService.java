package be.flutterbe.service;

import be.flutterbe.dto.request.NutritionLogRequest;
import be.flutterbe.dto.response.NutritionLogResponse;
import be.flutterbe.exception.AppException;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.mapper.NutritionLogMapper;
import be.flutterbe.model.Food;
import be.flutterbe.model.NutritionLog;
import be.flutterbe.model.User;
import be.flutterbe.repository.FoodRepository;
import be.flutterbe.repository.NutritionLogRepository;
import be.flutterbe.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class NutritionLogService {
    NutritionLogRepository nutritionLogRepository;
    NutritionLogMapper nutritionLogMapper;
    UserRepository userRepository;
    FoodRepository foodRepository;

    public NutritionLogResponse createNutritionLog(NutritionLogRequest request) {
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

        Food food = foodRepository.findById(request.getFoodId())
                .orElseThrow(() -> new EntityNotFoundException("Food not found"));

        NutritionLog log = nutritionLogMapper.toNutritionLog(request);
        log.setUser(user);
        log.setFood(food);

        return nutritionLogMapper.toNutritionLogResponse(nutritionLogRepository.save(log));
    }

    public NutritionLogResponse updateNutritionLog(Integer id, NutritionLogRequest request) {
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

        NutritionLog log = nutritionLogRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("NutritionLog not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        Food food = foodRepository.findById(request.getFoodId())
                .orElseThrow(() -> new EntityNotFoundException("Food not found"));

        nutritionLogMapper.updateNutritionLog(log, request);
        log.setUser(user);
        log.setFood(food);

        return nutritionLogMapper.toNutritionLogResponse(nutritionLogRepository.save(log));
    }

    public NutritionLogResponse getNutritionLog(Integer id) {
        NutritionLog log = nutritionLogRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("NutritionLog not found"));
        return nutritionLogMapper.toNutritionLogResponse(log);
    }

    public List<NutritionLogResponse> getAllNutritionLogs() {
        return nutritionLogMapper.toNutritionLogResponseList(nutritionLogRepository.findAll());
    }

    public List<NutritionLogResponse> getNutritionLogsByUser(Integer userId) {
        return nutritionLogMapper.toNutritionLogResponseList(nutritionLogRepository.findByUserId(userId));
    }

    public List<NutritionLogResponse> getNutritionLogsByUserAndDate(Integer userId, String date) {
        return nutritionLogMapper.toNutritionLogResponseList(nutritionLogRepository.findByUserIdAndDate(userId, date));
    }

    public void deleteNutritionLog(Integer id) {
        nutritionLogRepository.deleteById(id);
    }
}
