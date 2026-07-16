package com.hospital.mapper;

import com.hospital.dto.RegisterRequest;
import com.hospital.dto.UserDTO;
import com.hospital.entity.Role;
import com.hospital.entity.User;

public class UserMapper {

    private UserMapper() {
    }

    public static UserDTO toUserDTO(User user) {
        if (user == null) {
            return null;
        }

        return UserDTO.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole().getName().name())
                .build();
    }

    public static User toUser(RegisterRequest request, Role role) {
        if (request == null) {
            return null;
        }

        return User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(request.getPassword())   // We'll encrypt this later
                .phone(request.getPhone())
                .role(role)
                .active(true)
                .build();
    }
}