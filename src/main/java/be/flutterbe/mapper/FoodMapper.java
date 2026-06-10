package be.flutterbe.mapper;

import be.flutterbe.dto.request.FoodRequest;
import be.flutterbe.dto.response.FoodResponse;
import be.flutterbe.model.Food;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FoodMapper {
    @Mapping(target = "id", ignore = true)
    Food toFood(FoodRequest request);

    FoodResponse toFoodResponse(Food food);

    List<FoodResponse> toFoodResponseList(List<Food> foods);

    @Mapping(target = "id", ignore = true)
    void updateFood(@MappingTarget Food food, FoodRequest request);
}
