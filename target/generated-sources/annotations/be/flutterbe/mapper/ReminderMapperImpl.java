package be.flutterbe.mapper;

import be.flutterbe.dto.request.ReminderRequest;
import be.flutterbe.dto.response.ReminderResponse;
import be.flutterbe.model.Reminder;
import be.flutterbe.model.User;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-09T10:36:03+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class ReminderMapperImpl implements ReminderMapper {

    @Override
    public Reminder toReminder(ReminderRequest request) {
        if ( request == null ) {
            return null;
        }

        Reminder.ReminderBuilder reminder = Reminder.builder();

        reminder.type( request.getType() );
        reminder.time( request.getTime() );
        if ( request.getEnabled() != null ) {
            reminder.enabled( request.getEnabled() );
        }

        return reminder.build();
    }

    @Override
    public ReminderResponse toReminderResponse(Reminder reminder) {
        if ( reminder == null ) {
            return null;
        }

        ReminderResponse.ReminderResponseBuilder reminderResponse = ReminderResponse.builder();

        reminderResponse.userId( reminderUserId( reminder ) );
        reminderResponse.id( reminder.getId() );
        reminderResponse.type( reminder.getType() );
        reminderResponse.time( reminder.getTime() );
        reminderResponse.enabled( reminder.isEnabled() );

        return reminderResponse.build();
    }

    @Override
    public List<ReminderResponse> toReminderResponseList(List<Reminder> reminders) {
        if ( reminders == null ) {
            return null;
        }

        List<ReminderResponse> list = new ArrayList<ReminderResponse>( reminders.size() );
        for ( Reminder reminder : reminders ) {
            list.add( toReminderResponse( reminder ) );
        }

        return list;
    }

    @Override
    public void updateReminder(Reminder reminder, ReminderRequest request) {
        if ( request == null ) {
            return;
        }

        reminder.setType( request.getType() );
        reminder.setTime( request.getTime() );
        if ( request.getEnabled() != null ) {
            reminder.setEnabled( request.getEnabled() );
        }
    }

    private Integer reminderUserId(Reminder reminder) {
        if ( reminder == null ) {
            return null;
        }
        User user = reminder.getUser();
        if ( user == null ) {
            return null;
        }
        Integer id = user.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
