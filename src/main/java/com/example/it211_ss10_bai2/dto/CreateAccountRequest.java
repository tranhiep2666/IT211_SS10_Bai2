package com.example.it211_ss10_bai2.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateAccountRequest {

    private Long userId;

    private Double balance;
}