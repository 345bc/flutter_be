package be.flutterbe.mapper;

import be.flutterbe.dto.request.SleepRequest;
import be.flutterbe.dto.response.SleepResponse;
import be.flutterbe.model.Sleep;
import be.flutterbe.model.User;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-14T08:31:00+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class SleepMapperImpl implements SleepMapper {

    @Override
    public Sleep toSleep(SleepRequest request) {
        if ( request == null ) {
            return null;
        }

        Sleep.SleepBuilder sleep = Sleep.builder();

        sleep.date( request.getDate() );
        sleep.startTime( request.getStartTime() );
        sleep.endTime( request.getEndTime() );
        sleep.duration( request.getDuration() );
        sleep.qualityScore( request.getQualityScore() );

        return sleep.build();
    }

    @Override
    public SleepResponse toSleepResponse(Sleep sleep) {
        if ( sleep == null ) {
            return null;
        }

        SleepResponse.SleepResponseBuilder sleepResponse = SleepResponse.builder();

        sleepResponse.userId( sleepUserId( sleep ) );
        sleepResponse.id( sleep.getId() );
        sleepResponse.date( sleep.getDate() );
        sleepResponse.startTime( sleep.getStartTime() );
        sleepResponse.endTime( sleep.getEndTime() );
        sleepResponse.duration( sleep.getDuration() );
        sleepResponse.qualityScore( sleep.getQualityScore() );

        return sleepResponse.build();
    }

    @Override
    public List<SleepResponse> toSleepResponseList(List<Sleep> sleeps) {
        if ( sleeps == null ) {
            return null;
        }

        List<SleepResponse> list = new ArrayList<SleepResponse>( sleeps.size() );
        for ( Sleep sleep : sleeps ) {
            list.add( toSleepResponse( sleep ) );
        }

        return list;
    }

    @Override
    public void updateSleep(Sleep sleep, SleepRequest request) {
        if ( request == null ) {
            return;
        }

        sleep.setDate( request.getDate() );
        sleep.setStartTime( request.getStartTime() );
        sleep.setEndTime( request.getEndTime() );
        sleep.setDuration( request.getDuration() );
        sleep.setQualityScore( request.getQualityScore() );
    }

    private Integer sleepUserId(Sleep sleep) {
        if ( sleep == null ) {
            return null;
        }
        User user = sleep.getUser();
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
