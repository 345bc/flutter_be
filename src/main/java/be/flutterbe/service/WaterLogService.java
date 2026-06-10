package be.flutterbe.service;

import be.flutterbe.dto.request.WaterLogRequest;
import be.flutterbe.dto.response.WaterLogResponse;
import be.flutterbe.exception.AppException;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.mapper.WaterLogMapper;
import be.flutterbe.model.WaterLog;
import be.flutterbe.model.User;
import be.flutterbe.repository.WaterLogRepository;
import be.flutterbe.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class WaterLogService {
    WaterLogRepository waterLogRepository;
    WaterLogMapper waterLogMapper;
    UserRepository userRepository;

    public WaterLogResponse createWaterLog(WaterLogRequest request) {
        if (request.getDate() != null) {
            try {
                LocalDate logDate = LocalDate.parse(request.getDate());
                if (logDate.isAfter(LocalDate.now())) {
                    throw new AppException(ErrorCode.FUTURE_DATE);
                }
            } catch (java.time.format.DateTimeParseException e) {
                // ignore
            }
        }

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        WaterLog waterLog = waterLogMapper.toWaterLog(request);
        waterLog.setUser(user);

        return waterLogMapper.toWaterLogResponse(waterLogRepository.save(waterLog));
    }

    public WaterLogResponse updateWaterLog(Integer id, WaterLogRequest request) {
        WaterLog waterLog = waterLogRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("WaterLog not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        waterLogMapper.updateWaterLog(waterLog, request);
        waterLog.setUser(user);

        return waterLogMapper.toWaterLogResponse(waterLogRepository.save(waterLog));
    }

    public WaterLogResponse getWaterLog(Integer id) {
        WaterLog waterLog = waterLogRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("WaterLog not found"));
        return waterLogMapper.toWaterLogResponse(waterLog);
    }

    public List<WaterLogResponse> getWaterLogsByUser(Integer userId) {
        return waterLogMapper.toWaterLogResponseList(waterLogRepository.findByUserId(userId));
    }

    public Integer getTodayTotalWater(Integer userId) {
        String today = LocalDate.now().toString();
        List<WaterLog> todayLogs = waterLogRepository.findByUserIdAndDate(userId, today);
        return todayLogs.stream()
                .mapToInt(WaterLog::getAmount)
                .sum();
    }

    public void deleteWaterLog(Integer id) {
        waterLogRepository.deleteById(id);
    }
}
