package com.example.webfluxproject.service;

import com.example.webfluxproject.dto.ProductRequest;
import com.example.webfluxproject.dto.ProductResponse;
import com.example.webfluxproject.entity.Product;
import com.example.webfluxproject.mapper.ProductMapper;
import com.example.webfluxproject.repository.ProductRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Mono<ProductResponse> create(Mono<ProductRequest> request) {
        return request
                .map(ProductMapper::toEntity)
                .flatMap(repository::save)
                .map(ProductMapper::toResponse);
    }

    public Flux<ProductResponse> findAll() {
        return repository.findAll()
                .map(ProductMapper::toResponse);
    }

    public Mono<ProductResponse> findById(Long id) {
        return repository.findById(id)
                .map(ProductMapper::toResponse)
                .switchIfEmpty(Mono.error(new RuntimeException("Product not found")));
    }

    public Mono<ProductResponse> update(Long id, Mono<ProductRequest> request) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Product not found")))
                .flatMap(existing ->
                        request.map(ProductMapper::toEntity)
                                .map(p -> {
                                    p.setId(id);
                                    return p;
                                })
                )
                .flatMap(repository::save)
                .map(ProductMapper::toResponse);
    }

    public Mono<Void> delete(Long id) {
        return repository.deleteById(id);
    }

}
