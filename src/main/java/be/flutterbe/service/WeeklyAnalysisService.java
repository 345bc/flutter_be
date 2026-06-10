package be.flutterbe.service;

import be.flutterbe.dto.response.WeeklyAnalysisResponse;
import be.flutterbe.dto.response.WeeklyAnalysisResponse.MetricComparison;
import be.flutterbe.model.*;
import be.flutterbe.repository.*;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class WeeklyAnalysisService {
    ActivityRepository activityRepository;
    SleepRepository sleepRepository;
    BodyMeasurementRepository bodyMeasurementRepository;
    NutritionLogRepository nutritionLogRepository;
    EndUsersRepository endUsersRepository;

    public WeeklyAnalysisResponse getWeeklyAnalysis(Integer userId) {
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate currentSunday = currentMonday.plusDays(6);

        LocalDate previousMonday = currentMonday.minusDays(7);
        LocalDate previousSunday = previousMonday.plusDays(6);

        // Fetch logs
        List<Activity> activities = activityRepository.findByUserId(userId);
        List<Sleep> sleeps = sleepRepository.findByUserId(userId);
        List<BodyMeasurement> measurements = bodyMeasurementRepository.findByUserId(userId);
        List<NutritionLog> nutritionLogs = nutritionLogRepository.findByUserId(userId);

        double bmi = 22.0; // default normal
        EndUsers endUser = endUsersRepository.findByUserId(userId).stream().findFirst().orElse(null);
        if (endUser != null && endUser.getHeight() != null && endUser.getWeight() != null && endUser.getHeight() > 0) {
            double h = endUser.getHeight();
            if (h > 10) {
                h = h / 100.0;
            }
            bmi = endUser.getWeight() / (h * h);
        }

        String goalType = "STAY_HEALTHY";
        if (bmi > 24.9) {
            goalType = "LOSE_WEIGHT";
        } else if (bmi < 18.5) {
            goalType = "GAIN_MUSCLE";
        }

        // 1. Calculate Steps & Calories Burned
        double curSteps = 0, prevSteps = 0;
        double curCalBurned = 0, prevCalBurned = 0;
        for (Activity a : activities) {
            LocalDate d = parseDate(a.getDate());
            if (d == null) continue;
            if (isWithin(d, currentMonday, currentSunday)) {
                curSteps += a.getSteps() != null ? a.getSteps() : 0;
                curCalBurned += a.getCaloriesBurned() != null ? a.getCaloriesBurned() : 0;
            } else if (isWithin(d, previousMonday, previousSunday)) {
                prevSteps += a.getSteps() != null ? a.getSteps() : 0;
                prevCalBurned += a.getCaloriesBurned() != null ? a.getCaloriesBurned() : 0;
            }
        }

        // 2. Calculate Sleep Hours (duration in minutes converted to hours)
        double curSleepMins = 0, prevSleepMins = 0;
        int curSleepDays = 0, prevSleepDays = 0;
        for (Sleep s : sleeps) {
            LocalDate d = parseDate(s.getDate());
            if (d == null) continue;
            if (isWithin(d, currentMonday, currentSunday)) {
                curSleepMins += s.getDuration() != null ? s.getDuration() : 0;
                curSleepDays++;
            } else if (isWithin(d, previousMonday, previousSunday)) {
                prevSleepMins += s.getDuration() != null ? s.getDuration() : 0;
                prevSleepDays++;
            }
        }
        double curSleepAvg = curSleepDays > 0 ? (curSleepMins / curSleepDays) / 60.0 : 0.0;
        double prevSleepAvg = prevSleepDays > 0 ? (prevSleepMins / prevSleepDays) / 60.0 : 0.0;

        // 3. Calculate Weight and Heart Rate averages
        double curWeightSum = 0, prevWeightSum = 0;
        int curWeightDays = 0, prevWeightDays = 0;
        double curHRSum = 0, prevHRSum = 0;
        int curHRDays = 0, prevHRDays = 0;
        for (BodyMeasurement m : measurements) {
            LocalDate d = parseDate(m.getDate());
            if (d == null) continue;
            if (isWithin(d, currentMonday, currentSunday)) {
                if (m.getWeight() != null) {
                    curWeightSum += m.getWeight();
                    curWeightDays++;
                }
                if (m.getHeartRate() != null) {
                    curHRSum += m.getHeartRate();
                    curHRDays++;
                }
            } else if (isWithin(d, previousMonday, previousSunday)) {
                if (m.getWeight() != null) {
                    prevWeightSum += m.getWeight();
                    prevWeightDays++;
                }
                if (m.getHeartRate() != null) {
                    prevHRSum += m.getHeartRate();
                    prevHRDays++;
                }
            }
        }
        double curWeightAvg = curWeightDays > 0 ? curWeightSum / curWeightDays : 0.0;
        double prevWeightAvg = prevWeightDays > 0 ? prevWeightSum / prevWeightDays : 0.0;
        double curHRAvg = curHRDays > 0 ? curHRSum / curHRDays : 0.0;
        double prevHRAvg = prevHRDays > 0 ? prevHRSum / prevHRDays : 0.0;

        // 4. Calculate Calories Consumed
        double curCalConsumed = 0, prevCalConsumed = 0;
        for (NutritionLog log : nutritionLogs) {
            LocalDate d = parseDate(log.getDate());
            if (d == null) continue;
            double cals = log.getFood() != null && log.getFood().getCalories() != null
                    ? log.getFood().getCalories() * (log.getQuantity() != null ? log.getQuantity() : 1.0)
                    : 0.0;
            if (isWithin(d, currentMonday, currentSunday)) {
                curCalConsumed += cals;
            } else if (isWithin(d, previousMonday, previousSunday)) {
                prevCalConsumed += cals;
            }
        }

        // Comparisons
        MetricComparison stepsComp = compare(curSteps, prevSteps);
        MetricComparison sleepComp = compare(curSleepAvg, prevSleepAvg);
        MetricComparison burnComp = compare(curCalBurned, prevCalBurned);
        MetricComparison consumeComp = compare(curCalConsumed, prevCalConsumed);
        MetricComparison hrComp = compare(curHRAvg, prevHRAvg);
        MetricComparison weightComp = compare(curWeightAvg, prevWeightAvg);

        // Generate Health Advice List
        List<String> advices = new ArrayList<>();

        // Steps advice
        if (stepsComp.getDifferencePercentage() < 0.0) {
            advices.add("Số bước chân tuần này giảm so với tuần trước. Hãy cố gắng đi bộ nhẹ nhàng 15-20 phút sau các bữa ăn chính để tăng thời gian vận động.");
        } else if (stepsComp.getCurrentWeekValue() > 0) {
            advices.add("Tuyệt vời! Bạn đang duy trì vận động rất tốt khi số bước chân tuần này tăng lên. Tiếp tục phát huy nhé!");
        }

        // Sleep advice
        if (curSleepAvg > 0.0 && curSleepAvg < 7.0) {
            advices.add("Thời gian ngủ trung bình tuần này của bạn dưới 7 tiếng. Bạn nên thiết lập giờ đi ngủ cố định trước 23h đêm để bảo vệ cơ tim và phục hồi sức khỏe.");
        } else if (sleepComp.getDifferencePercentage() < -5.0) {
            advices.add("Chỉ số thời gian ngủ giảm sút so với tuần trước. Hãy cố gắng tắt điện thoại 30 phút trước khi lên giường để giấc ngủ sâu hơn.");
        }

        // Goal-specific nutrition/calories advice
        if ("LOSE_WEIGHT".equalsIgnoreCase(goalType)) {
            if (consumeComp.getDifferencePercentage() > 5.0) {
                advices.add("Lưu ý: Bạn đang có mục tiêu Giảm cân nhưng calo nạp vào tuần này lại tăng lên. Hãy kiểm soát chất ngọt và dầu mỡ kỹ hơn.");
            } else if (consumeComp.getDifferencePercentage() < 0.0 && curCalConsumed > 0) {
                advices.add("Rất tốt! Calo nạp vào đã giảm so với tuần trước, bạn đang đi đúng hướng thâm hụt calo để giảm cân an toàn.");
            }
        } else if ("GAIN_MUSCLE".equalsIgnoreCase(goalType)) {
            if (consumeComp.getDifferencePercentage() < -5.0) {
                advices.add("Cảnh báo: Mục tiêu của bạn là Tăng cơ nhưng calo nạp vào lại giảm sút. Hãy bổ sung thêm bữa phụ giàu đạm (như trứng, các loại hạt) sau tập.");
            } else if (consumeComp.getDifferencePercentage() > 0.0) {
                advices.add("Tốt lắm! Lượng calo nạp vào tăng nhẹ, giúp thặng dư calo để cơ bắp phục hồi và phát triển.");
            }
        }

        // Heart rate advice
        if (curHRAvg > 85) {
            advices.add("Nhịp tim trung bình tuần này hơi cao. Nếu có cảm giác hồi hộp hoặc mệt mỏi, hãy giảm bớt cafein và tập các bài hít thở sâu để điều hòa.");
        }

        // Weight trend advice
        if ("LOSE_WEIGHT".equalsIgnoreCase(goalType) && weightComp.getDifferencePercentage() > 1.0) {
            advices.add("Cân nặng có xu hướng tăng nhẹ. Đừng quá lo lắng, hãy uống đủ nước, tiếp tục tập luyện và chú ý ghi chép cặn kẽ calo bữa ăn.");
        } else if ("GAIN_MUSCLE".equalsIgnoreCase(goalType) && weightComp.getDifferencePercentage() > 0.5) {
            advices.add("Cân nặng của bạn đang tăng đều đặn, cơ bắp đang phát triển tốt cùng chế độ tập luyện kháng lực.");
        }

        if (advices.isEmpty()) {
            advices.add("Các chỉ số sức khỏe của bạn đang ở mức cân bằng. Hãy duy trì thói quen ghi chép hằng ngày để có kết quả chính xác hơn.");
        }

        return WeeklyAnalysisResponse.builder()
                .steps(stepsComp)
                .sleepHours(sleepComp)
                .caloriesBurned(burnComp)
                .caloriesConsumed(consumeComp)
                .averageHeartRate(hrComp)
                .averageWeight(weightComp)
                .healthAdvices(advices)
                .build();
    }

    private LocalDate parseDate(String dateStr) {
        try {
            return LocalDate.parse(dateStr);
        } catch (Exception e) {
            return null;
        }
    }

    private boolean isWithin(LocalDate d, LocalDate start, LocalDate end) {
        return !d.isBefore(start) && !d.isAfter(end);
    }

    private MetricComparison compare(Double current, Double previous) {
        if (previous == null || previous == 0.0) {
            return MetricComparison.builder()
                    .currentWeekValue(round(current))
                    .previousWeekValue(0.0)
                    .differencePercentage(0.0)
                    .isIncrease(current > 0.0)
                    .build();
        }
        double diff = ((current - previous) / previous) * 100.0;
        return MetricComparison.builder()
                .currentWeekValue(round(current))
                .previousWeekValue(round(previous))
                .differencePercentage(round(diff))
                .isIncrease(diff >= 0.0)
                .build();
    }

    private double round(double val) {
        return Math.round(val * 10.0) / 10.0;
    }
}
