package be.flutterbe.controller.admin;

import be.flutterbe.model.*;
import be.flutterbe.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class AdminWebControllerTest {

    private UserRepository userRepository;
    private WaterLogRepository waterLogRepository;
    private ActivityRepository activityRepository;
    private SleepRepository sleepRepository;
    private NutritionLogRepository nutritionLogRepository;
    private MoodEntryRepository moodEntryRepository;
    private EndUsersRepository endUsersRepository;
    private RoleRepository roleRepository;
    private PasswordEncoder passwordEncoder;
    private BodyMeasurementRepository bodyMeasurementRepository;

    private AdminWebController controller;
    private User sampleUser;
    private Model model;
    private Principal principal;
    private RedirectAttributes redirectAttributes;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        waterLogRepository = mock(WaterLogRepository.class);
        activityRepository = mock(ActivityRepository.class);
        sleepRepository = mock(SleepRepository.class);
        nutritionLogRepository = mock(NutritionLogRepository.class);
        moodEntryRepository = mock(MoodEntryRepository.class);
        endUsersRepository = mock(EndUsersRepository.class);
        roleRepository = mock(RoleRepository.class);
        passwordEncoder = mock(PasswordEncoder.class);
        bodyMeasurementRepository = mock(BodyMeasurementRepository.class);

        controller = new AdminWebController(
                userRepository,
                waterLogRepository,
                activityRepository,
                sleepRepository,
                nutritionLogRepository,
                moodEntryRepository,
                endUsersRepository,
                roleRepository,
                passwordEncoder,
                bodyMeasurementRepository
        );

        sampleUser = User.builder()
                .id(1)
                .name("Tuan Test")
                .email("tuan@example.com")
                .passwordHash("hashed")
                .roles(new HashSet<>())
                .build();

        model = mock(Model.class);
        principal = mock(Principal.class);
        when(principal.getName()).thenReturn("admin@example.com");
        redirectAttributes = mock(RedirectAttributes.class);
    }

    @Test
    void testDashboard() {
        when(userRepository.count()).thenReturn(5L);
        when(waterLogRepository.count()).thenReturn(10L);
        when(userRepository.findAll()).thenReturn(List.of(sampleUser));

        String view = controller.dashboard(model, principal);

        assertEquals("admin/dashboard", view);
        verify(model).addAttribute("totalUsers", 5L);
        verify(model).addAttribute("adminEmail", "admin@example.com");
    }

    @Test
    void testUsersList() {
        when(userRepository.findAll()).thenReturn(List.of(sampleUser));

        String view = controller.users(model, principal);

        assertEquals("admin/users", view);
        verify(model).addAttribute(eq("users"), anyList());
    }

    @Test
    void testUserDetails_Success() {
        when(userRepository.findById(1)).thenReturn(Optional.of(sampleUser));
        when(waterLogRepository.findByUserId(1)).thenReturn(new ArrayList<>());
        when(activityRepository.findByUserId(1)).thenReturn(new ArrayList<>());
        when(sleepRepository.findByUserId(1)).thenReturn(new ArrayList<>());
        when(nutritionLogRepository.findByUserId(1)).thenReturn(new ArrayList<>());
        when(moodEntryRepository.findByUserId(1)).thenReturn(new ArrayList<>());
        when(bodyMeasurementRepository.findByUserId(1)).thenReturn(new ArrayList<>());

        String view = controller.userDetails(1, model, principal);

        assertEquals("admin/user-details", view);
        verify(model).addAttribute("targetUser", sampleUser);
    }

    @Test
    void testUserDetails_NotFound() {
        when(userRepository.findById(99)).thenReturn(Optional.empty());

        String view = controller.userDetails(99, model, principal);

        assertEquals("redirect:/admin/users", view);
    }

    @Test
    void testEditUserForm_Success() {
        when(userRepository.findById(1)).thenReturn(Optional.of(sampleUser));
        when(roleRepository.findAll()).thenReturn(new ArrayList<>());

        String view = controller.editUserForm(1, model, principal);

        assertEquals("admin/edit-user", view);
    }

    @Test
    void testEditUserSave_Success() {
        when(userRepository.findById(1)).thenReturn(Optional.of(sampleUser));
        when(passwordEncoder.encode("newpass")).thenReturn("encodedpass");
        
        Roles mockRole = Roles.builder().id(1).name("ADMIN").build();
        when(roleRepository.findByName("ADMIN")).thenReturn(Optional.of(mockRole));

        String view = controller.editUserSave(1, "New Name", "new@example.com", "newpass", List.of("ADMIN"), redirectAttributes);

        assertEquals("redirect:/admin/users", view);
        verify(userRepository).save(any(User.class));
    }

    @Test
    void testDeleteUser_Success() {
        String view = controller.deleteUser(1, redirectAttributes);

        assertEquals("redirect:/admin/users", view);
        verify(userRepository).deleteById(1);
    }
}
