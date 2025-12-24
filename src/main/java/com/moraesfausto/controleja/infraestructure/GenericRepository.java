package com.moraesfausto.controleja.infraestructure;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean
public interface GenericRepository<T> extends MongoRepository<T, String> {
}
