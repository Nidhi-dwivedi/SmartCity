package com.smartcity.smartcity.config;

import com.smartcity.smartcity.model.User;
import com.smartcity.smartcity.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminLoader {

    @Bean
    CommandLineRunner createAdmin(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.findByUsername("admin").isEmpty()) {
                repo.save(new User(
                        "admin",
                        encoder.encode("admin123"),
                        "ADMIN"
                ));
            }
        };
    }
}
