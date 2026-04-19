package com.aibootcamp.capstone.mysql.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "flipkart_users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "user_name", nullable = false)
    private String userName;

}
