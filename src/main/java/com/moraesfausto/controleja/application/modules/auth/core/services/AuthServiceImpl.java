package com.moraesfausto.controleja.application.modules.auth.core.services;

import java.util.HashMap;
import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.moraesfausto.controleja.application.modules.auth.domain.request.LoginRequestDTO;
import com.moraesfausto.controleja.application.modules.auth.domain.response.LoginResponseDTO;
import com.moraesfausto.controleja.application.modules.users.core.service.UserService;
import com.moraesfausto.controleja.application.modules.users.domain.requests.CreateUserDTO;
import com.moraesfausto.controleja.application.modules.users.domain.response.CreateUserResponse;

@Service
public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserService userService;

    public AuthServiceImpl(final AuthenticationManager authenticationManager, final JwtTokenProvider jwtTokenProvider,
            final UserService userService) {
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
        this.userService = userService;
    }

    @Override
    public CreateUserResponse register(final CreateUserDTO createUserDTO) {
        return CreateUserResponse.fromUser(userService.create(createUserDTO));
    }

    @Override
    public LoginResponseDTO login(final LoginRequestDTO loginRequestDTO) {

        final Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDTO.email(), loginRequestDTO.password()));

        final UserDetails user = (UserDetails) authentication.getPrincipal();
        final String token = jwtTokenProvider.generateToken(user.getUsername(), new HashMap<>());

        return new LoginResponseDTO(token);
    }
}
