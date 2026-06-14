package be.flutterbe.mapper;

import be.flutterbe.dto.request.NutritionLogRequest;
import be.flutterbe.dto.response.NutritionLogResponse;
import be.flutterbe.model.NutritionLog;
import be.flutterbe.model.User;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-14T08:31:00+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class NutritionLogMapperImpl implements NutritionLogMapper {

    @Autowired
    private FoodMapper foodMapper;

    @Override
    public NutritionLog toNutritionLog(NutritionLogRequest request) {
        if ( request == null ) {
            return null;
        }

        NutritionLog.NutritionLogBuilder nutritionLog = NutritionLog.builder();

        nutritionLog.date( request.getDate() );
        nutritionLog.mealType( request.getMealType() );
        nutritionLog.quantity( request.getQuantity() );

        return nutritionLog.build();
    }

    @Override
    public NutritionLogResponse toNutritionLogResponse(NutritionLog nutritionLog) {
        if ( nutritionLog == null ) {
            return null;
        }

        NutritionLogResponse.NutritionLogResponseBuilder nutritionLogResponse = NutritionLogResponse.builder();

        nutritionLogResponse.userId( nutritionLogUserId( nutritionLog ) );
        nutritionLogResponse.food( foodMapper.toFoodResponse( nutritionLog.getFood() ) );
        nutritionLogResponse.id( nutritionLog.getId() );
        nutritionLogResponse.date( nutritionLog.getDate() );
        nutritionLogResponse.mealType( nutritionLog.getMealType() );
        nutritionLogResponse.quantity( nutritionLog.getQuantity() );

        return nutritionLogResponse.build();
    }

    @Override
    public List<NutritionLogResponse> toNutritionLogResponseList(List<NutritionLog> nutritionLogs) {
        if ( nutritionLogs == null ) {
            return null;
        }

        List<NutritionLogResponse> list = new ArrayList<NutritionLogResponse>( nutritionLogs.size() );
        for ( NutritionLog nutritionLog : nutritionLogs ) {
            list.add( toNutritionLogResponse( nutritionLog ) );
        }

        return list;
    }

    @Override
    public void updateNutritionLog(NutritionLog nutritionLog, NutritionLogRequest request) {
        if ( request == null ) {
            return;
        }

        nutritionLog.setDate( request.getDate() );
        nutritionLog.setMealType( request.getMealType() );
        nutritionLog.setQuantity( request.getQuantity() );
    }

    private Integer nutritionLogUserId(NutritionLog nutritionLog) {
        if ( nutritionLog == null ) {
            return null;
        }
        User user = nutritionLog.getUser();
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
