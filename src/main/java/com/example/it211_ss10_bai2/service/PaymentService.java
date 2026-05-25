package com.example.it211_ss10_bai2.service;

import com.example.it211_ss10_bai2.dto.PaymentRequest;
import com.example.it211_ss10_bai2.entity.Order;
import com.example.it211_ss10_bai2.entity.User;
import com.example.it211_ss10_bai2.entity.UserAccount;
import com.example.it211_ss10_bai2.repository.OrderRepository;
import com.example.it211_ss10_bai2.repository.UserAccountRepository;
import com.example.it211_ss10_bai2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    @Transactional
    public void pay(PaymentRequest request) {

        try {
            if (request.getAmount() == 9999) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            Order order = orderRepository.findById(request.getOrderId())
                    .orElseThrow(() -> new RuntimeException("Order not found"));

            UserAccount account = accountRepository.findByUserId(user.getId())
                    .orElseThrow(() -> new RuntimeException("Account not found"));
            if (!order.getUser().getId().equals(user.getId())) {

                log.warn("Payment rejected - orderId={} does not belong to userId={}",
                        order.getId(),
                        user.getId());

                throw new RuntimeException("Order does not belong to user");
            }

            if ("PAID".equals(order.getStatus())) {

                log.warn("Payment rejected - orderId={} already PAID",
                        order.getId());

                throw new RuntimeException("Order already paid");
            }

            // Check balance
            if (account.getBalance() < request.getAmount()) {

                log.warn("Payment rejected - insufficient balance for userId={}",
                        user.getId());

                throw new RuntimeException("Insufficient balance");
            }
            account.setBalance(account.getBalance() - request.getAmount());
            order.setStatus("PAID");
            accountRepository.save(account);
            orderRepository.save(order);
            log.info(
                    "Payment success - orderId={}, userId={}, amount={}, remainingBalance={}",
                    order.getId(),
                    user.getId(),
                    request.getAmount(),
                    account.getBalance()
            );

        } catch (RuntimeException e) {

            if (
                    e.getMessage().contains("not found") ||
                            e.getMessage().contains("already paid") ||
                            e.getMessage().contains("Insufficient") ||
                            e.getMessage().contains("does not belong")
            ) {

                log.warn("Payment failed - orderId={}, userId={}, reason={}",
                        request.getOrderId(),
                        request.getUserId(),
                        e.getMessage());

            } else {

                log.error("System error while processing payment", e);
            }

            throw e;
        }
    }
}