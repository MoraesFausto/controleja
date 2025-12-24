package com.moraesfausto.controleja.application.modules.users.domain.requests;

public record CreateUserDTO(String email, String password) {

    public CreateUserDTO {
        if (email.isBlank() || password.isBlank()) {
            throw new IllegalArgumentException("Neither the email nor ther password can be blank");
        }
    }
}