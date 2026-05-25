package com.example.it211_ss10_bai2.controller;

import com.example.it211_ss10_bai2.dto.CreateAccountRequest;
import com.example.it211_ss10_bai2.entity.UserAccount;
import com.example.it211_ss10_bai2.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<UserAccount> create(
            @RequestBody CreateAccountRequest request
    ) {
        return ResponseEntity.ok(accountService.createAccount(request));
    }
}
