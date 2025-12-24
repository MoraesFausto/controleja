package com.moraesfausto.controleja.application.core;

import java.util.List;
import java.util.Optional;

public interface GenericService<T> {

    List<T> findAll();

    Optional<T> findById(String id);

    T save(T entity);

    void deleteById(String id);
}
