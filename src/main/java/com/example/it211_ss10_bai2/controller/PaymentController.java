package com.example.it211_ss10_bai2.controller;

import com.example.it211_ss10_bai2.dto.PaymentRequest;
import com.example.it211_ss10_bai2.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public ResponseEntity<String> pay(
            @RequestBody PaymentRequest request
    ) {

        paymentService.pay(request);

        return ResponseEntity.ok("Payment success");
    }
}
