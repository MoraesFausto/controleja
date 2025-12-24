package com.moraesfausto.controleja.application.modules.users.core.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.moraesfausto.controleja.application.core.GenericServiceImpl;
import com.moraesfausto.controleja.application.modules.users.domain.models.User;
import com.moraesfausto.controleja.application.modules.users.domain.requests.CreateUserDTO;
import com.moraesfausto.controleja.infraestructure.GenericRepository;

@Service
public class UserService extends GenericServiceImpl<User> {
    private final PasswordEncoder passwordEncoder;

    protected UserService(final GenericRepository<User> repository, final PasswordEncoder passwordEncoder) {
        super(repository);
        this.passwordEncoder = passwordEncoder;
    }

    public User create(final CreateUserDTO createUserDTO) {
        final String encryptedPassword = this.passwordEncoder.encode(createUserDTO.password());
        final User registeredUser = User.builder().email(createUserDTO.email()).password(encryptedPassword).build();
        return save(registeredUser);
    }
}
