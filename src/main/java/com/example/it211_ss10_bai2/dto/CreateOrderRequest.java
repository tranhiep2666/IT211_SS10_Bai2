package com.example.it211_ss10_bai2.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateOrderRequest {

    private Long userId;

    private Double totalAmount;
}