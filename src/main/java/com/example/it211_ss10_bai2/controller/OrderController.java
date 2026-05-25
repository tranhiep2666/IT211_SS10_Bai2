package com.example.it211_ss10_bai2.controller;

import com.example.it211_ss10_bai2.dto.CreateOrderRequest;
import com.example.it211_ss10_bai2.entity.Order;
import com.example.it211_ss10_bai2.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> create(
            @RequestBody CreateOrderRequest request
    ) {
        return ResponseEntity.ok(orderService.createOrder(request));
    }
}