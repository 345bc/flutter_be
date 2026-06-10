package be.flutterbe.mapper;

import be.flutterbe.dto.request.FoodRequest;
import be.flutterbe.dto.response.FoodResponse;
import be.flutterbe.model.Food;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-09T10:36:02+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class FoodMapperImpl implements FoodMapper {

    @Override
    public Food toFood(FoodRequest request) {
        if ( request == null ) {
            return null;
        }

        Food.FoodBuilder food = Food.builder();

        food.name( request.getName() );
        food.calories( request.getCalories() );
        food.protein( request.getProtein() );
        food.carbs( request.getCarbs() );
        food.fat( request.getFat() );

        return food.build();
    }

    @Override
    public FoodResponse toFoodResponse(Food food) {
        if ( food == null ) {
            return null;
        }

        FoodResponse.FoodResponseBuilder foodResponse = FoodResponse.builder();

        foodResponse.id( food.getId() );
        foodResponse.name( food.getName() );
        foodResponse.calories( food.getCalories() );
        foodResponse.protein( food.getProtein() );
        foodResponse.carbs( food.getCarbs() );
        foodResponse.fat( food.getFat() );

        return foodResponse.build();
    }

    @Override
    public List<FoodResponse> toFoodResponseList(List<Food> foods) {
        if ( foods == null ) {
            return null;
        }

        List<FoodResponse> list = new ArrayList<FoodResponse>( foods.size() );
        for ( Food food : foods ) {
            list.add( toFoodResponse( food ) );
        }

        return list;
    }

    @Override
    public void updateFood(Food food, FoodRequest request) {
        if ( request == null ) {
            return;
        }

        food.setName( request.getName() );
        food.setCalories( request.getCalories() );
        food.setProtein( request.getProtein() );
        food.setCarbs( request.getCarbs() );
        food.setFat( request.getFat() );
    }
}
