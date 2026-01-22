package com.example.webfluxproject.mapper;

import com.example.webfluxproject.dto.ProductRequest;
import com.example.webfluxproject.dto.ProductResponse;
import com.example.webfluxproject.entity.Product;
import com.example.webfluxproject.repository.ProductRepository;
import org.springframework.beans.BeanUtils;

public class ProductMapper {
    private ProductMapper() {
    }

    public static Product toEntity(ProductRequest request) {
        return new Product(
                null,
                request.getName(),
                request.getPrice()
        );
    }

    public static ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice()
        );
    }
}
