package com.example.it211_ss10_bai2.service;

import com.example.it211_ss10_bai2.dto.CreateOrderRequest;
import com.example.it211_ss10_bai2.entity.Order;
import com.example.it211_ss10_bai2.entity.User;
import com.example.it211_ss10_bai2.repository.OrderRepository;
import com.example.it211_ss10_bai2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Order createOrder(CreateOrderRequest request) {

        try {

            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            Order order = Order.builder()
                    .user(user)
                    .totalAmount(request.getTotalAmount())
                    .status("PENDING")
                    .build();

            Order saved = orderRepository.save(order);

            log.info("Create order success - orderId={}, userId={}, amount={}",
                    saved.getId(),
                    user.getId(),
                    saved.getTotalAmount());

            return saved;

        } catch (RuntimeException e) {

            log.warn("Create order failed - userId={}, reason={}",
                    request.getUserId(),
                    e.getMessage());

            throw e;
        }
    }
}
