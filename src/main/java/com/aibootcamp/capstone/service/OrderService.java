package com.aibootcamp.capstone.service;

import com.aibootcamp.capstone.mysql.entity.Order;
import com.aibootcamp.capstone.mysql.repo.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);

    public ResponseEntity<Order> getOrderById(Integer orderId) {

        logger.info("Fetching order with ID: {}", orderId);

        Order order = orderRepository.findById(orderId).orElse(null);
        if(order == null)
            return ResponseEntity.notFound().build();
        else
            return ResponseEntity.ok(order);
    }
}
