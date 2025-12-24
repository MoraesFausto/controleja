package com.moraesfausto.controleja.application.modules.users.core.presentation;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.moraesfausto.controleja.application.modules.users.core.service.UserService;
import com.moraesfausto.controleja.application.modules.users.domain.models.User;
import com.moraesfausto.controleja.application.modules.users.domain.requests.CreateUserDTO;
import com.moraesfausto.controleja.application.modules.users.domain.response.CreateUserResponse;

@RestController("/users")
public class UserController {
    private final UserService userService;

    public UserController(final UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/")
    private ResponseEntity<CreateUserResponse> createUser(@RequestBody CreateUserDTO createUserDTO) {
        final User user = userService.create(createUserDTO);
        return ResponseEntity.ok(CreateUserResponse.fromUser(user));
    }
}
