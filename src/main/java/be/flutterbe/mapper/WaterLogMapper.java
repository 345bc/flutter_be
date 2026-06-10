package be.flutterbe.mapper;

import be.flutterbe.dto.request.WaterLogRequest;
import be.flutterbe.dto.response.WaterLogResponse;
import be.flutterbe.model.WaterLog;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface WaterLogMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    WaterLog toWaterLog(WaterLogRequest request);

    @Mapping(target = "userId", source = "user.id")
    WaterLogResponse toWaterLogResponse(WaterLog waterLog);

    List<WaterLogResponse> toWaterLogResponseList(List<WaterLog> waterLogs);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateWaterLog(@MappingTarget WaterLog waterLog, WaterLogRequest request);
}
