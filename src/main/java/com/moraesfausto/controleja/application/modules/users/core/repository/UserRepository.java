package com.moraesfausto.controleja.application.modules.users.core.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.moraesfausto.controleja.application.modules.users.domain.models.User;
import com.moraesfausto.controleja.infraestructure.GenericRepository;

@Repository
public interface UserRepository extends GenericRepository<User> {
    Optional<User> findByEmail(String email);
}
