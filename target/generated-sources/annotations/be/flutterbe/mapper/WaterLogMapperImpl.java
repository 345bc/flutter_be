package be.flutterbe.mapper;

import be.flutterbe.dto.request.WaterLogRequest;
import be.flutterbe.dto.response.WaterLogResponse;
import be.flutterbe.model.User;
import be.flutterbe.model.WaterLog;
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
public class WaterLogMapperImpl implements WaterLogMapper {

    @Override
    public WaterLog toWaterLog(WaterLogRequest request) {
        if ( request == null ) {
            return null;
        }

        WaterLog.WaterLogBuilder waterLog = WaterLog.builder();

        waterLog.date( request.getDate() );
        waterLog.amount( request.getAmount() );

        return waterLog.build();
    }

    @Override
    public WaterLogResponse toWaterLogResponse(WaterLog waterLog) {
        if ( waterLog == null ) {
            return null;
        }

        WaterLogResponse.WaterLogResponseBuilder waterLogResponse = WaterLogResponse.builder();

        waterLogResponse.userId( waterLogUserId( waterLog ) );
        waterLogResponse.id( waterLog.getId() );
        waterLogResponse.date( waterLog.getDate() );
        waterLogResponse.amount( waterLog.getAmount() );

        return waterLogResponse.build();
    }

    @Override
    public List<WaterLogResponse> toWaterLogResponseList(List<WaterLog> waterLogs) {
        if ( waterLogs == null ) {
            return null;
        }

        List<WaterLogResponse> list = new ArrayList<WaterLogResponse>( waterLogs.size() );
        for ( WaterLog waterLog : waterLogs ) {
            list.add( toWaterLogResponse( waterLog ) );
        }

        return list;
    }

    @Override
    public void updateWaterLog(WaterLog waterLog, WaterLogRequest request) {
        if ( request == null ) {
            return;
        }

        waterLog.setDate( request.getDate() );
        waterLog.setAmount( request.getAmount() );
    }

    private Integer waterLogUserId(WaterLog waterLog) {
        if ( waterLog == null ) {
            return null;
        }
        User user = waterLog.getUser();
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
