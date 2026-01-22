package com.example.webfluxproject.repository;

import com.example.webfluxproject.entity.Product;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface ProductRepository
        extends ReactiveCrudRepository<Product, Long> {
}
