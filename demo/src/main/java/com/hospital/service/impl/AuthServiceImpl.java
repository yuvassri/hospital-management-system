package com.hospital.service.impl;

import com.hospital.dto.LoginRequest;
import com.hospital.dto.LoginResponse;
import com.hospital.dto.RegisterRequest;
import com.hospital.dto.UserDTO;
import com.hospital.entity.Role;
import com.hospital.entity.RoleType;
import com.hospital.entity.User;
import com.hospital.mapper.UserMapper;
import com.hospital.repository.RoleRepository;
import com.hospital.repository.UserRepository;
import com.hospital.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    @Override
    public UserDTO register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Role role = roleRepository.findByName(RoleType.valueOf(request.getRole().toUpperCase()))
                .orElseThrow(() -> new RuntimeException("Role not found"));

        User user = UserMapper.toUser(request, role);

        User savedUser = userRepository.save(user);

        return UserMapper.toUserDTO(savedUser);
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        return LoginResponse.builder()
                .message("Login feature will be implemented after JWT")
                .token("")
                .build();
    }
}