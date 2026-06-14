package be.flutterbe.mapper;

import be.flutterbe.dto.request.ActivityRequest;
import be.flutterbe.dto.response.ActivityResponse;
import be.flutterbe.model.Activity;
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
public class ActivityMapperImpl implements ActivityMapper {

    @Override
    public Activity toActivity(ActivityRequest request) {
        if ( request == null ) {
            return null;
        }

        Activity.ActivityBuilder activity = Activity.builder();

        activity.date( request.getDate() );
        activity.steps( request.getSteps() );
        activity.distance( request.getDistance() );
        activity.caloriesBurned( request.getCaloriesBurned() );
        activity.source( request.getSource() );

        return activity.build();
    }

    @Override
    public ActivityResponse toActivityResponse(Activity activity) {
        if ( activity == null ) {
            return null;
        }

        ActivityResponse.ActivityResponseBuilder activityResponse = ActivityResponse.builder();

        activityResponse.userId( activityUserId( activity ) );
        activityResponse.id( activity.getId() );
        activityResponse.date( activity.getDate() );
        activityResponse.steps( activity.getSteps() );
        activityResponse.distance( activity.getDistance() );
        activityResponse.caloriesBurned( activity.getCaloriesBurned() );
        activityResponse.source( activity.getSource() );

        return activityResponse.build();
    }

    @Override
    public List<ActivityResponse> toActivityResponseList(List<Activity> activities) {
        if ( activities == null ) {
            return null;
        }

        List<ActivityResponse> list = new ArrayList<ActivityResponse>( activities.size() );
        for ( Activity activity : activities ) {
            list.add( toActivityResponse( activity ) );
        }

        return list;
    }

    @Override
    public void updateActivity(Activity activity, ActivityRequest request) {
        if ( request == null ) {
            return;
        }

        activity.setDate( request.getDate() );
        activity.setSteps( request.getSteps() );
        activity.setDistance( request.getDistance() );
        activity.setCaloriesBurned( request.getCaloriesBurned() );
        activity.setSource( request.getSource() );
    }

    private Integer activityUserId(Activity activity) {
        if ( activity == null ) {
            return null;
        }
        User user = activity.getUser();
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
