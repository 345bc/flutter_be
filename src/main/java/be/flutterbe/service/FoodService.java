package be.flutterbe.service;

import be.flutterbe.dto.request.FoodRequest;
import be.flutterbe.dto.response.FoodResponse;
import be.flutterbe.mapper.FoodMapper;
import be.flutterbe.model.Food;
import be.flutterbe.repository.FoodRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class FoodService {
    FoodRepository foodRepository;
    FoodMapper foodMapper;

    public FoodResponse createFood(FoodRequest request) {
        Food food = foodMapper.toFood(request);
        return foodMapper.toFoodResponse(foodRepository.save(food));
    }

    public FoodResponse updateFood(Integer id, FoodRequest request) {
        Food food = foodRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Food not found"));

        foodMapper.updateFood(food, request);
        return foodMapper.toFoodResponse(foodRepository.save(food));
    }

    public FoodResponse getFood(Integer id) {
        Food food = foodRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Food not found"));
        return foodMapper.toFoodResponse(food);
    }

    public List<FoodResponse> getAllFoods() {
        return foodMapper.toFoodResponseList(foodRepository.findAll());
    }

    public List<FoodResponse> searchFoods(String name) {
        return foodMapper.toFoodResponseList(foodRepository.findByNameContainingIgnoreCase(name));
    }

    public void deleteFood(Integer id) {
        foodRepository.deleteById(id);
    }
}
