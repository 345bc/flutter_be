package be.flutterbe.mapper;

import be.flutterbe.dto.request.ActivityRequest;
import be.flutterbe.dto.response.ActivityResponse;
import be.flutterbe.model.Activity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ActivityMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    Activity toActivity(ActivityRequest request);

    @Mapping(target = "userId", source = "user.id")
    ActivityResponse toActivityResponse(Activity activity);

    List<ActivityResponse> toActivityResponseList(List<Activity> activities);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateActivity(@MappingTarget Activity activity, ActivityRequest request);
}
