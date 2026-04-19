package com.aibootcamp.capstone.configuration;

import com.aibootcamp.capstone.dto.EmptyRequest;
import com.aibootcamp.capstone.dto.OrderRequest;
import com.aibootcamp.capstone.dto.UserQuery;
import com.aibootcamp.capstone.mysql.entity.Order;
import com.aibootcamp.capstone.service.OrderService;
import com.aibootcamp.capstone.service.RagService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.function.Function;

@Configuration
public class ToolsConfig {

    @Bean
    @Description("Retrieve order details by order ID including user and product info")
    public Function<OrderRequest, Order> orderDetails(OrderService orderService) {
        return request -> {
            var response = orderService.getOrderById(request.orderId());
            return response != null ? response.getBody() : null;
        };
    }

    @Bean
    @Description("Get current date time")
    public Function<EmptyRequest, String> currentDateTime() {
        return req -> LocalDateTime.now().toString();
    }

    @Bean
    @Description("Retieve instructions/troubleshooting steps for order related queries")
    public Function<UserQuery, String> orderTroubleshooting(RagService ragService) {
        return request -> {
            String query = request.query();
            return ragService.retrieveInstructions(query).getBody();
        };
    }
}
