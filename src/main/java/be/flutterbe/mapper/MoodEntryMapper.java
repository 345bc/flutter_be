package be.flutterbe.mapper;

import be.flutterbe.dto.request.MoodEntryRequest;
import be.flutterbe.dto.response.MoodEntryResponse;
import be.flutterbe.model.MoodEntry;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MoodEntryMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    MoodEntry toMoodEntry(MoodEntryRequest request);

    @Mapping(target = "userId", source = "user.id")
    MoodEntryResponse toMoodEntryResponse(MoodEntry moodEntry);

    List<MoodEntryResponse> toMoodEntryResponseList(List<MoodEntry> moodEntries);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateMoodEntry(@MappingTarget MoodEntry moodEntry, MoodEntryRequest request);
}
