package be.flutterbe.mapper;

import be.flutterbe.dto.request.BodyMeasurementRequest;
import be.flutterbe.dto.response.BodyMeasurementResponse;
import be.flutterbe.model.BodyMeasurement;
import be.flutterbe.model.User;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-09T10:36:03+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class BodyMeasurementMapperImpl implements BodyMeasurementMapper {

    @Override
    public BodyMeasurement toBodyMeasurement(BodyMeasurementRequest request) {
        if ( request == null ) {
            return null;
        }

        BodyMeasurement.BodyMeasurementBuilder bodyMeasurement = BodyMeasurement.builder();

        bodyMeasurement.date( request.getDate() );
        bodyMeasurement.weight( request.getWeight() );
        bodyMeasurement.bodyFatPercentage( request.getBodyFatPercentage() );
        bodyMeasurement.bloodPressure( request.getBloodPressure() );
        bodyMeasurement.bloodGlucose( request.getBloodGlucose() );
        bodyMeasurement.heartRate( request.getHeartRate() );

        return bodyMeasurement.build();
    }

    @Override
    public BodyMeasurementResponse toBodyMeasurementResponse(BodyMeasurement bodyMeasurement) {
        if ( bodyMeasurement == null ) {
            return null;
        }

        BodyMeasurementResponse.BodyMeasurementResponseBuilder bodyMeasurementResponse = BodyMeasurementResponse.builder();

        bodyMeasurementResponse.userId( bodyMeasurementUserId( bodyMeasurement ) );
        bodyMeasurementResponse.id( bodyMeasurement.getId() );
        bodyMeasurementResponse.date( bodyMeasurement.getDate() );
        bodyMeasurementResponse.weight( bodyMeasurement.getWeight() );
        bodyMeasurementResponse.bodyFatPercentage( bodyMeasurement.getBodyFatPercentage() );
        bodyMeasurementResponse.bloodPressure( bodyMeasurement.getBloodPressure() );
        bodyMeasurementResponse.bloodGlucose( bodyMeasurement.getBloodGlucose() );
        bodyMeasurementResponse.heartRate( bodyMeasurement.getHeartRate() );

        return bodyMeasurementResponse.build();
    }

    @Override
    public List<BodyMeasurementResponse> toBodyMeasurementResponseList(List<BodyMeasurement> bodyMeasurements) {
        if ( bodyMeasurements == null ) {
            return null;
        }

        List<BodyMeasurementResponse> list = new ArrayList<BodyMeasurementResponse>( bodyMeasurements.size() );
        for ( BodyMeasurement bodyMeasurement : bodyMeasurements ) {
            list.add( toBodyMeasurementResponse( bodyMeasurement ) );
        }

        return list;
    }

    @Override
    public void updateBodyMeasurement(BodyMeasurement bodyMeasurement, BodyMeasurementRequest request) {
        if ( request == null ) {
            return;
        }

        bodyMeasurement.setDate( request.getDate() );
        bodyMeasurement.setWeight( request.getWeight() );
        bodyMeasurement.setBodyFatPercentage( request.getBodyFatPercentage() );
        bodyMeasurement.setBloodPressure( request.getBloodPressure() );
        bodyMeasurement.setBloodGlucose( request.getBloodGlucose() );
        bodyMeasurement.setHeartRate( request.getHeartRate() );
    }

    private Integer bodyMeasurementUserId(BodyMeasurement bodyMeasurement) {
        if ( bodyMeasurement == null ) {
            return null;
        }
        User user = bodyMeasurement.getUser();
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
