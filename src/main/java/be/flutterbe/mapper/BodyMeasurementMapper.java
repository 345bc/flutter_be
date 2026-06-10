package be.flutterbe.mapper;

import be.flutterbe.dto.request.BodyMeasurementRequest;
import be.flutterbe.dto.response.BodyMeasurementResponse;
import be.flutterbe.model.BodyMeasurement;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BodyMeasurementMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    BodyMeasurement toBodyMeasurement(BodyMeasurementRequest request);

    @Mapping(target = "userId", source = "user.id")
    BodyMeasurementResponse toBodyMeasurementResponse(BodyMeasurement bodyMeasurement);

    List<BodyMeasurementResponse> toBodyMeasurementResponseList(List<BodyMeasurement> bodyMeasurements);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateBodyMeasurement(@MappingTarget BodyMeasurement bodyMeasurement, BodyMeasurementRequest request);
}
