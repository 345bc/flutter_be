package be.flutterbe.service;

import be.flutterbe.dto.request.MoodEntryRequest;
import be.flutterbe.dto.response.MoodEntryResponse;
import be.flutterbe.exception.AppException;
import be.flutterbe.exception.ErrorCode;
import be.flutterbe.mapper.MoodEntryMapper;
import be.flutterbe.model.MoodEntry;
import be.flutterbe.model.User;
import be.flutterbe.repository.MoodEntryRepository;
import be.flutterbe.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class MoodEntryService {
    MoodEntryRepository moodEntryRepository;
    MoodEntryMapper moodEntryMapper;
    UserRepository userRepository;

    public MoodEntryResponse createMoodEntry(MoodEntryRequest request) {
        if (request.getDate() != null) {
            try {
                java.time.LocalDate logDate = java.time.LocalDate.parse(request.getDate());
                if (logDate.isAfter(java.time.LocalDate.now())) {
                    throw new AppException(ErrorCode.FUTURE_DATE);
                }
            } catch (java.time.format.DateTimeParseException e) {
                // ignore
            }
        }

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        MoodEntry entry = moodEntryMapper.toMoodEntry(request);
        entry.setUser(user);

        return moodEntryMapper.toMoodEntryResponse(moodEntryRepository.save(entry));
    }

    public MoodEntryResponse updateMoodEntry(Integer id, MoodEntryRequest request) {
        if (request.getDate() != null) {
            try {
                java.time.LocalDate logDate = java.time.LocalDate.parse(request.getDate());
                if (logDate.isAfter(java.time.LocalDate.now())) {
                    throw new AppException(ErrorCode.FUTURE_DATE);
                }
            } catch (java.time.format.DateTimeParseException e) {
                // ignore
            }
        }

        MoodEntry entry = moodEntryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("MoodEntry not found"));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        moodEntryMapper.updateMoodEntry(entry, request);
        entry.setUser(user);

        return moodEntryMapper.toMoodEntryResponse(moodEntryRepository.save(entry));
    }

    public MoodEntryResponse getMoodEntry(Integer id) {
        MoodEntry entry = moodEntryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("MoodEntry not found"));
        return moodEntryMapper.toMoodEntryResponse(entry);
    }

    public List<MoodEntryResponse> getAllMoodEntries() {
        return moodEntryMapper.toMoodEntryResponseList(moodEntryRepository.findAll());
    }

    public List<MoodEntryResponse> getMoodEntriesByUser(Integer userId) {
        return moodEntryMapper.toMoodEntryResponseList(moodEntryRepository.findByUserId(userId));
    }

    public void deleteMoodEntry(Integer id) {
        moodEntryRepository.deleteById(id);
    }
}
