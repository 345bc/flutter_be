package be.flutterbe.mapper;

import be.flutterbe.dto.request.SleepRequest;
import be.flutterbe.dto.response.SleepResponse;
import be.flutterbe.model.Sleep;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SleepMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    Sleep toSleep(SleepRequest request);

    @Mapping(target = "userId", source = "user.id")
    SleepResponse toSleepResponse(Sleep sleep);

    List<SleepResponse> toSleepResponseList(List<Sleep> sleeps);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateSleep(@MappingTarget Sleep sleep, SleepRequest request);
}
