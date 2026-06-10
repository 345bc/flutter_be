package be.flutterbe.dto.response;

import lombok.*;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WeeklyAnalysisResponse {
    private MetricComparison steps;
    private MetricComparison sleepHours;
    private MetricComparison caloriesBurned;
    private MetricComparison caloriesConsumed;
    private MetricComparison averageHeartRate;
    private MetricComparison averageWeight;
    private List<String> healthAdvices;

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MetricComparison {
        private Double currentWeekValue;
        private Double previousWeekValue;
        private Double differencePercentage;
        private Boolean isIncrease;
    }
}
