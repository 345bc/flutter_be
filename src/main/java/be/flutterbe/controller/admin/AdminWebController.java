package be.flutterbe.controller.admin;

import be.flutterbe.model.WaterLog;
import be.flutterbe.model.Roles;
import be.flutterbe.model.User;
import be.flutterbe.model.Activity;
import be.flutterbe.model.Sleep;
import be.flutterbe.model.NutritionLog;
import be.flutterbe.model.MoodEntry;
import be.flutterbe.model.BodyMeasurement;
import be.flutterbe.repository.*;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Controller xử lý các trang Admin Web UI (Thymeleaf).
 * Tất cả route bắt đầu bằng /admin/ và yêu cầu role ADMIN (session-based).
 */
@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AdminWebController {

    UserRepository userRepository;
    WaterLogRepository waterLogRepository;
    ActivityRepository activityRepository;
    SleepRepository sleepRepository;
    NutritionLogRepository nutritionLogRepository;
    MoodEntryRepository moodEntryRepository;
    EndUsersRepository endUsersRepository;
    RoleRepository roleRepository;
    PasswordEncoder passwordEncoder;
    BodyMeasurementRepository bodyMeasurementRepository;

    // ─── Login ────────────────────────────────────────────────────────────────

    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String error,
                            @RequestParam(required = false) String logout,
                            Model model) {
        if (error != null) {
            model.addAttribute("errorMsg", "Email hoặc mật khẩu không đúng, hoặc tài khoản không có quyền Admin.");
        }
        if (logout != null) {
            model.addAttribute("logoutMsg", "Bạn đã đăng xuất thành công.");
        }
        return "admin/login";
    }

    // ─── Dashboard ────────────────────────────────────────────────────────────

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model, Principal principal) {
        long totalUsers     = userRepository.count();
        long totalWaterLogs = waterLogRepository.count();
        long totalActivity  = activityRepository.count();
        long totalSleep     = sleepRepository.count();
        long totalNutrition = nutritionLogRepository.count();
        long totalMood      = moodEntryRepository.count();

        List<User> recentUsers = userRepository.findAll()
                .stream()
                .sorted((a, b) -> b.getId() - a.getId())
                .limit(5)
                .toList();

        model.addAttribute("adminEmail", principal != null ? principal.getName() : "Admin");
        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("totalWaterLogs", totalWaterLogs);
        model.addAttribute("totalActivity", totalActivity);
        model.addAttribute("totalSleep", totalSleep);
        model.addAttribute("totalNutrition", totalNutrition);
        model.addAttribute("totalMood", totalMood);
        model.addAttribute("recentUsers", recentUsers);
        model.addAttribute("currentPage", "dashboard");
        return "admin/dashboard";
    }

    // ─── Users — List ─────────────────────────────────────────────────────────

    @GetMapping("/users")
    public String users(Model model, Principal principal) {
        List<User> users = userRepository.findAll()
                .stream()
                .sorted((a, b) -> b.getId() - a.getId())
                .toList();
        model.addAttribute("users", users);
        model.addAttribute("adminEmail", principal != null ? principal.getName() : "Admin");
        model.addAttribute("currentPage", "users");
        return "admin/users";
    }

    // ─── Users — Details (GET logs) ────────────────────────────────────────────

    @GetMapping("/users/{id}/details")
    public String userDetails(@PathVariable Integer id, Model model, Principal principal) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isEmpty()) {
            return "redirect:/admin/users";
        }
        User user = userOpt.get();

        List<WaterLog> waterLogs = waterLogRepository.findByUserId(id).stream()
                .sorted((a, b) -> b.getDate().compareTo(a.getDate()))
                .toList();
        List<Activity> activities = activityRepository.findByUserId(id).stream()
                .sorted((a, b) -> b.getDate().compareTo(a.getDate()))
                .toList();
        List<Sleep> sleepLogs = sleepRepository.findByUserId(id).stream()
                .sorted((a, b) -> b.getDate().compareTo(a.getDate()))
                .toList();
        List<NutritionLog> nutritionLogs = nutritionLogRepository.findByUserId(id).stream()
                .sorted((a, b) -> b.getDate().compareTo(a.getDate()))
                .toList();
        List<MoodEntry> moodEntries = moodEntryRepository.findByUserId(id).stream()
                .sorted((a, b) -> b.getDate().compareTo(a.getDate()))
                .toList();
        List<BodyMeasurement> bodyMeasurements = bodyMeasurementRepository.findByUserId(id).stream()
                .sorted((a, b) -> b.getDate().compareTo(a.getDate()))
                .toList();

        model.addAttribute("targetUser", user);
        model.addAttribute("waterLogs", waterLogs);
        model.addAttribute("activities", activities);
        model.addAttribute("sleepLogs", sleepLogs);
        model.addAttribute("nutritionLogs", nutritionLogs);
        model.addAttribute("moodEntries", moodEntries);
        model.addAttribute("bodyMeasurements", bodyMeasurements);
        model.addAttribute("adminEmail", principal != null ? principal.getName() : "Admin");
        model.addAttribute("currentPage", "users");
        return "admin/user-details";
    }

    // ─── Users — Edit (GET form) ───────────────────────────────────────────────

    @GetMapping("/users/{id}/edit")
    public String editUserForm(@PathVariable Integer id, Model model, Principal principal) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isEmpty()) {
            return "redirect:/admin/users";
        }
        User user = userOpt.get();
        List<Roles> allRoles = roleRepository.findAll();
        Set<String> userRoleNames = user.getRoles().stream()
                .map(Roles::getName)
                .collect(Collectors.toSet());

        model.addAttribute("editUser", user);
        model.addAttribute("allRoles", allRoles);
        model.addAttribute("userRoleNames", userRoleNames);
        model.addAttribute("adminEmail", principal != null ? principal.getName() : "Admin");
        model.addAttribute("currentPage", "users");
        return "admin/edit-user";
    }

    // ─── Users — Edit (POST save) ──────────────────────────────────────────────

    @PostMapping("/users/{id}/edit")
    public String editUserSave(@PathVariable Integer id,
                               @RequestParam String name,
                               @RequestParam String email,
                               @RequestParam(required = false) String newPassword,
                               @RequestParam(required = false) List<String> roles,
                               RedirectAttributes redirectAttributes) {
        try {
            User user = userRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            user.setName(name);
            user.setEmail(email);

            if (newPassword != null && !newPassword.isBlank()) {
                user.setPasswordHash(passwordEncoder.encode(newPassword));
            }

            if (roles != null && !roles.isEmpty()) {
                Set<Roles> newRoles = roles.stream()
                        .map(roleName -> roleRepository.findByName(roleName)
                                .orElseThrow(() -> new RuntimeException("Role not found: " + roleName)))
                        .collect(Collectors.toSet());
                user.setRoles(newRoles);
            }
            userRepository.save(user);

            redirectAttributes.addFlashAttribute("successMsg", "Cập nhật người dùng \"" + name + "\" thành công.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Lỗi khi cập nhật: " + e.getMessage());
        }
        return "redirect:/admin/users";
    }

    // ─── Users — Delete ────────────────────────────────────────────────────────

    @PostMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            userRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("successMsg", "Đã xóa người dùng thành công.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMsg", "Không thể xóa người dùng: " + e.getMessage());
        }
        return "redirect:/admin/users";
    }

}
