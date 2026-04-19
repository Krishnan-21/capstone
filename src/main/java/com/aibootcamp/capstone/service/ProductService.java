package com.aibootcamp.capstone.service;

import com.aibootcamp.capstone.mysql.entity.Product;
import com.aibootcamp.capstone.mysql.repo.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public ResponseEntity<Product> getProductById(int id) {
        Product product = productRepository.findById(id).orElse(null);
        if(product == null)
            return ResponseEntity.notFound().build();
        else
            return ResponseEntity.ok(product);

    }
}
