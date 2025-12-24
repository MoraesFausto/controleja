package com.moraesfausto.controleja.application.modules.users.domain.response;

import com.moraesfausto.controleja.application.modules.users.domain.models.User;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class CreateUserResponse {
    private final String email;
    private final String message;

    public static CreateUserResponse fromUser(final User user){
        return new CreateUserResponse(user.getEmail(), "Criado com sucesso");
    }
}
