package com.hospital.service;

import com.hospital.dto.LoginRequest;
import com.hospital.dto.LoginResponse;
import com.hospital.dto.RegisterRequest;
import com.hospital.dto.UserDTO;

public interface AuthService {

    UserDTO register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

}