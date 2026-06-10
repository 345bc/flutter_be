package be.flutterbe.mapper;

import be.flutterbe.dto.request.MoodEntryRequest;
import be.flutterbe.dto.response.MoodEntryResponse;
import be.flutterbe.model.MoodEntry;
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
public class MoodEntryMapperImpl implements MoodEntryMapper {

    @Override
    public MoodEntry toMoodEntry(MoodEntryRequest request) {
        if ( request == null ) {
            return null;
        }

        MoodEntry.MoodEntryBuilder moodEntry = MoodEntry.builder();

        moodEntry.date( request.getDate() );
        moodEntry.moodScore( request.getMoodScore() );
        moodEntry.notes( request.getNotes() );

        return moodEntry.build();
    }

    @Override
    public MoodEntryResponse toMoodEntryResponse(MoodEntry moodEntry) {
        if ( moodEntry == null ) {
            return null;
        }

        MoodEntryResponse.MoodEntryResponseBuilder moodEntryResponse = MoodEntryResponse.builder();

        moodEntryResponse.userId( moodEntryUserId( moodEntry ) );
        moodEntryResponse.id( moodEntry.getId() );
        moodEntryResponse.date( moodEntry.getDate() );
        moodEntryResponse.moodScore( moodEntry.getMoodScore() );
        moodEntryResponse.notes( moodEntry.getNotes() );

        return moodEntryResponse.build();
    }

    @Override
    public List<MoodEntryResponse> toMoodEntryResponseList(List<MoodEntry> moodEntries) {
        if ( moodEntries == null ) {
            return null;
        }

        List<MoodEntryResponse> list = new ArrayList<MoodEntryResponse>( moodEntries.size() );
        for ( MoodEntry moodEntry : moodEntries ) {
            list.add( toMoodEntryResponse( moodEntry ) );
        }

        return list;
    }

    @Override
    public void updateMoodEntry(MoodEntry moodEntry, MoodEntryRequest request) {
        if ( request == null ) {
            return;
        }

        moodEntry.setDate( request.getDate() );
        moodEntry.setMoodScore( request.getMoodScore() );
        moodEntry.setNotes( request.getNotes() );
    }

    private Integer moodEntryUserId(MoodEntry moodEntry) {
        if ( moodEntry == null ) {
            return null;
        }
        User user = moodEntry.getUser();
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
