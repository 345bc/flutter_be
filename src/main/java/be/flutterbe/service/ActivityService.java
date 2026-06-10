package be.flutterbe.service;

import be.flutterbe.dto.request.ActivityRequest;
import be.flutterbe.dto.response.ActivityResponse;
import be.flutterbe.exception.AppException;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.mapper.ActivityMapper;
import be.flutterbe.model.Activity;
import be.flutterbe.model.User;
import be.flutterbe.repository.ActivityRepository;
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
public class ActivityService {
    ActivityRepository activityRepository;
    ActivityMapper activityMapper;
    UserRepository userRepository;

    public ActivityResponse createActivity(ActivityRequest request) {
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

        Activity activity = activityMapper.toActivity(request);
        activity.setUser(user);

        return activityMapper.toActivityResponse(activityRepository.save(activity));
    }

    public ActivityResponse updateActivity(Integer id, ActivityRequest request) {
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

        Activity activity = activityRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Activity not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        activityMapper.updateActivity(activity, request);
        activity.setUser(user);

        return activityMapper.toActivityResponse(activityRepository.save(activity));
    }

    public ActivityResponse getActivity(Integer id) {
        Activity activity = activityRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Activity not found"));
        return activityMapper.toActivityResponse(activity);
    }

    public List<ActivityResponse> getAllActivities() {
        return activityMapper.toActivityResponseList(activityRepository.findAll());
    }

    public List<ActivityResponse> getActivitiesByUser(Integer userId) {
        return activityMapper.toActivityResponseList(activityRepository.findByUserId(userId));
    }

    public void deleteActivity(Integer id) {
        activityRepository.deleteById(id);
    }
}
