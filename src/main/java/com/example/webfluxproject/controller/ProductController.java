package com.example.webfluxproject.controller;


import com.example.webfluxproject.dto.ProductRequest;
import com.example.webfluxproject.dto.ProductResponse;
import com.example.webfluxproject.service.ProductService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public Mono<ProductResponse> create(Mono<ProductRequest> request) {
        return productService.create(request);
    }

    @GetMapping
    public Flux<ProductResponse> findAll() {
        return productService.findAll();
    }

    @GetMapping("/{id}")
   public  Mono<ProductResponse> findById(@PathVariable Long id) {
        return productService.findById(id);
    }

    @PutMapping("/{id}")
    public Mono<ProductResponse> update(@PathVariable Long id, @RequestBody Mono<ProductRequest> request) {
        return productService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) {
        return productService.delete(id);
    }
}
