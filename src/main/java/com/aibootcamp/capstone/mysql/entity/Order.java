package com.aibootcamp.capstone.mysql.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "flipkart_orders")
@Data
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Integer orderId;

    @Column(name = "order_status", nullable = false)
    private String orderStatus;

    @Column(name = "eta_delivery_date")
    private LocalDate expectedDeliveryDate;

    @Column(name = "order_date")
    private LocalDate orderDate;

    @Column(name = "bill_amount", nullable = false)
    private float billAmount;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
}
