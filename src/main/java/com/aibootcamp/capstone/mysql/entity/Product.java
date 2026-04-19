package com.aibootcamp.capstone.mysql.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "flipkart_products")
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Integer productId;

    @Column(name = "product_name", nullable = false)
    private String productName;

    @Column(name = "product_category", nullable = false)
    private String productCategory;

    @Column(name = "current_price", nullable = false)
    private float currentPrice;
}
