package com.example.it211_ss10_bai2.service;

import com.example.it211_ss10_bai2.dto.CreateAccountRequest;
import com.example.it211_ss10_bai2.entity.User;
import com.example.it211_ss10_bai2.entity.UserAccount;
import com.example.it211_ss10_bai2.repository.UserAccountRepository;
import com.example.it211_ss10_bai2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountService {

    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    public UserAccount createAccount(CreateAccountRequest request) {

        try {

            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            UserAccount account = UserAccount.builder()
                    .user(user)
                    .balance(request.getBalance())
                    .build();

            UserAccount saved = accountRepository.save(account);

            log.info("Create account success - userId={}, balance={}",
                    user.getId(),
                    saved.getBalance());

            return saved;

        } catch (RuntimeException e) {

            log.warn("Create account failed - userId={}, reason={}",
                    request.getUserId(),
                    e.getMessage());

            throw e;
        }
    }
}
