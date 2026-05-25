package com.example.it211_ss10_bai2.repository;

import com.example.it211_ss10_bai2.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
