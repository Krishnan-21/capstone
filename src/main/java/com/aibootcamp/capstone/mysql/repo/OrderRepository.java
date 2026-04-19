package com.aibootcamp.capstone.mysql.repo;

import com.aibootcamp.capstone.mysql.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}
