package com.sweetshop;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.sweetshop.entity.User;
import com.sweetshop.repository.UserRepository;

@Configuration
public class DataInitializer {

    @Autowired
    private BCryptPasswordEncoder encoder;

    @Bean
    CommandLineRunner init(UserRepository repo) {
        return args -> {
            if (repo.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRole("ADMIN");
                repo.save(admin);
            }
        };
    }
}
