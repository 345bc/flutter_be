package be.flutterbe.mapper;

import be.flutterbe.dto.request.NutritionLogRequest;
import be.flutterbe.dto.response.NutritionLogResponse;
import be.flutterbe.model.NutritionLog;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {FoodMapper.class})
public interface NutritionLogMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "food", ignore = true)
    NutritionLog toNutritionLog(NutritionLogRequest request);

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "food", source = "food")
    NutritionLogResponse toNutritionLogResponse(NutritionLog nutritionLog);

    List<NutritionLogResponse> toNutritionLogResponseList(List<NutritionLog> nutritionLogs);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "food", ignore = true)
    void updateNutritionLog(@MappingTarget NutritionLog nutritionLog, NutritionLogRequest request);
}
