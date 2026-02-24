package com.SupplyChainManagement.SupplyChainManagement;

import com.SupplyChainManagement.SupplyChainManagement.user.Repository.UserRepo;
import com.SupplyChainManagement.SupplyChainManagement.user.entity.Role;
import com.SupplyChainManagement.SupplyChainManagement.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@SpringBootApplication
@RequiredArgsConstructor
@EnableMethodSecurity
public class SupplyChainManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(SupplyChainManagementApplication.class, args);
	}

    @Bean
    CommandLineRunner seedAdmin(
            UserRepo userRepository,
            PasswordEncoder passwordEncoder,
            @Value("${appseed.admin.name}") String name,
            @Value("${appseed.admin.email}") String email,
            @Value("${appseed.admin.password}") String password
    ) {
        return args -> {

            if (!userRepository.existsByEmail(email)) {

                User admin = User.builder()
                        .name(name)
                        .email(email)
                        .passwordHash(passwordEncoder.encode(password))
                        .role(Role.ADMIN)
                        .build();

                userRepository.save(admin);

                System.out.println("Default admin created");
            }
        };
    }
}
