package be.flutterbe.mapper;

import be.flutterbe.dto.request.ReminderRequest;
import be.flutterbe.dto.response.ReminderResponse;
import be.flutterbe.model.Reminder;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReminderMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    Reminder toReminder(ReminderRequest request);

    @Mapping(target = "userId", source = "user.id")
    ReminderResponse toReminderResponse(Reminder reminder);

    List<ReminderResponse> toReminderResponseList(List<Reminder> reminders);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateReminder(@MappingTarget Reminder reminder, ReminderRequest request);
}
