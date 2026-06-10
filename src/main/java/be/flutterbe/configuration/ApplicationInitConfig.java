package be.flutterbe.configuration;

import be.flutterbe.enums.Role;
import be.flutterbe.model.WaterLog;
import be.flutterbe.model.Roles;
import be.flutterbe.model.User;
import be.flutterbe.repository.WaterLogRepository;
import be.flutterbe.repository.RoleRepository;
import be.flutterbe.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class ApplicationInitConfig {
    PasswordEncoder passwordEncoder;
    RoleRepository roleRepository;
    WaterLogRepository waterLogRepository;

    @Bean
    ApplicationRunner initApplicationRunner(UserRepository userRepository) {
        return args -> {
            if (roleRepository.findByName(Role.ADMIN.name()).isEmpty()) {
                roleRepository.save(Roles.builder().id(1).name(Role.ADMIN.name()).build());
            }
            if (roleRepository.findByName(Role.USER.name()).isEmpty()) {
                roleRepository.save(Roles.builder().id(2).name(Role.USER.name()).build());
            }

            if (userRepository.findByEmail("admin@health.com").isEmpty()) {
                Roles adminRole = roleRepository.findByName(Role.ADMIN.name())
                        .orElseThrow(() -> new RuntimeException("Role ADMIN not found"));

                User user = User.builder()
                        .name("admin")
                        .email("admin@health.com")
                        .passwordHash(passwordEncoder.encode("abc"))
                        .roles(Set.of(adminRole))
                        .build();

                userRepository.save(user);
                log.warn("Default Admin has been created with email admin@health.com and password abc");
            }

            // Khởi tạo nhật ký uống nước mẫu (WaterLog)
            if (waterLogRepository.count() == 0) {
                User admin = userRepository.findByEmail("admin@health.com").orElse(null);
                if (admin != null) {
                    WaterLog wl1 = WaterLog.builder()
                            .user(admin)
                            .amount(250)
                            .date("2026-06-06")
                            .build();
                    waterLogRepository.save(wl1);

                    WaterLog wl2 = WaterLog.builder()
                            .user(admin)
                            .amount(500)
                            .date("2026-06-06")
                            .build();
                    waterLogRepository.save(wl2);

                    WaterLog wl3 = WaterLog.builder()
                            .user(admin)
                            .amount(350)
                            .date("2026-06-05")
                            .build();
                    waterLogRepository.save(wl3);

                    log.warn("Sample water logs have been initialized for default admin.");
                }
            }
        };
    }
}
