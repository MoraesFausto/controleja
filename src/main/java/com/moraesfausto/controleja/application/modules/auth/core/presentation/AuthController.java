package com.moraesfausto.controleja.application.modules.auth.core.presentation;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.moraesfausto.controleja.application.modules.auth.core.services.AuthService;
import com.moraesfausto.controleja.application.modules.auth.domain.request.LoginRequestDTO;
import com.moraesfausto.controleja.application.modules.auth.domain.response.LoginResponseDTO;
import com.moraesfausto.controleja.application.modules.users.domain.requests.CreateUserDTO;
import com.moraesfausto.controleja.application.modules.users.domain.response.CreateUserResponse;

@RestController
@RequestMapping("auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(final AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    private ResponseEntity<CreateUserResponse> register(@RequestBody final CreateUserDTO createUserDTO) {
        return ResponseEntity.ok(authService.register(createUserDTO));
    }

    @PostMapping("/login")
    private ResponseEntity<LoginResponseDTO> login(@RequestBody final LoginRequestDTO loginRequestDTO) {
        return ResponseEntity.ok(authService.login(loginRequestDTO));
    }
}
