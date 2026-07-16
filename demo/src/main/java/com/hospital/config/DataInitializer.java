package com.hospital.config;

import com.hospital.entity.Role;
import com.hospital.entity.RoleType;
import com.hospital.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final RoleRepository roleRepository;

    @Bean
    CommandLineRunner initRoles() {
        return args -> {

            if (roleRepository.count() == 0) {

                roleRepository.save(
                        Role.builder()
                                .name(RoleType.ADMIN)
                                .build());

                roleRepository.save(
                        Role.builder()
                                .name(RoleType.DOCTOR)
                                .build());

                roleRepository.save(
                        Role.builder()
                                .name(RoleType.RECEPTIONIST)
                                .build());

                roleRepository.save(
                        Role.builder()
                                .name(RoleType.PATIENT)
                                .build());

                System.out.println("Roles inserted successfully.");
            }

        };
    }

}