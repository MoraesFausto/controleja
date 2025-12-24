package com.moraesfausto.controleja.application.modules.auth.core.services;

import com.moraesfausto.controleja.application.modules.auth.domain.request.LoginRequestDTO;
import com.moraesfausto.controleja.application.modules.auth.domain.response.LoginResponseDTO;
import com.moraesfausto.controleja.application.modules.users.domain.requests.CreateUserDTO;
import com.moraesfausto.controleja.application.modules.users.domain.response.CreateUserResponse;

public interface AuthService {
    CreateUserResponse register(CreateUserDTO createUserDTO);
    LoginResponseDTO login(LoginRequestDTO loginRequestDTO);
}
