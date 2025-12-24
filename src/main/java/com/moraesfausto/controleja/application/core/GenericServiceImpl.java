package com.moraesfausto.controleja.application.core;

import java.util.List;
import java.util.Optional;

import com.moraesfausto.controleja.infraestructure.GenericRepository;

public class GenericServiceImpl<T> implements GenericService<T> {
    protected final GenericRepository<T> repository;

    protected GenericServiceImpl(final GenericRepository<T> repository) {
        this.repository = repository;
    }

    @Override
    public List<T> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<T> findById(final String id) {
        return repository.findById(id);
    }

    @Override
    public T save(final T entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(final String id) {
        repository.deleteById(id);
    }
}
