package com.aibootcamp.capstone.mysql.repo;

import com.aibootcamp.capstone.mysql.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}
