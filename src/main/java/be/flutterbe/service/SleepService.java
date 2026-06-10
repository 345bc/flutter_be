package be.flutterbe.service;

import be.flutterbe.dto.request.SleepRequest;
import be.flutterbe.dto.response.SleepResponse;
import be.flutterbe.exception.AppException;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.mapper.SleepMapper;
import be.flutterbe.model.Sleep;
import be.flutterbe.model.User;
import be.flutterbe.repository.SleepRepository;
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
public class SleepService {
    SleepRepository sleepRepository;
    SleepMapper sleepMapper;
    UserRepository userRepository;

    public SleepResponse createSleep(SleepRequest request) {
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

        Sleep sleep = sleepMapper.toSleep(request);
        sleep.setUser(user);

        return sleepMapper.toSleepResponse(sleepRepository.save(sleep));
    }

    public SleepResponse updateSleep(Integer id, SleepRequest request) {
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

        Sleep sleep = sleepRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sleep not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        sleepMapper.updateSleep(sleep, request);
        sleep.setUser(user);

        return sleepMapper.toSleepResponse(sleepRepository.save(sleep));
    }

    public SleepResponse getSleep(Integer id) {
        Sleep sleep = sleepRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Sleep not found"));
        return sleepMapper.toSleepResponse(sleep);
    }

    public List<SleepResponse> getAllSleeps() {
        return sleepMapper.toSleepResponseList(sleepRepository.findAll());
    }

    public List<SleepResponse> getSleepsByUser(Integer userId) {
        return sleepMapper.toSleepResponseList(sleepRepository.findByUserId(userId));
    }

    public void deleteSleep(Integer id) {
        sleepRepository.deleteById(id);
    }
}
