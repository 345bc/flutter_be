package be.flutterbe.service;

import be.flutterbe.dto.request.ReminderRequest;
import be.flutterbe.dto.response.ReminderResponse;
import be.flutterbe.exception.AppException;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.mapper.ReminderMapper;
import be.flutterbe.model.Reminder;
import be.flutterbe.model.User;
import be.flutterbe.repository.ReminderRepository;
import be.flutterbe.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ReminderService {
    ReminderRepository reminderRepository;
    ReminderMapper reminderMapper;
    UserRepository userRepository;

    public ReminderResponse createOrUpdateReminder(ReminderRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        Reminder reminder = reminderRepository.findByUserIdAndType(
                request.getUserId(), request.getType().toLowerCase()
        ).orElseGet(() -> {
            Reminder newReminder = new Reminder();
            newReminder.setUser(user);
            newReminder.setType(request.getType().toLowerCase());
            return newReminder;
        });

        reminder.setTime(request.getTime());
        reminder.setEnabled(request.getEnabled());

        return reminderMapper.toReminderResponse(reminderRepository.save(reminder));
    }

    public List<ReminderResponse> getRemindersByUser(Integer userId) {
        return reminderMapper.toReminderResponseList(reminderRepository.findByUserId(userId));
    }
}
