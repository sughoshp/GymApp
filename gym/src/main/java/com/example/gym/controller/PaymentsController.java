package com.example.gym.controller;

import com.example.gym.services.PaymentsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentsController {
    // This controller will handle requests related to payments
    private final PaymentsService paymentsService;

    @PostMapping("/process")
    public String processPayment() {
        return paymentsService.processPayment();
    }
    @PostMapping("/refund")
    public String processRefund() {
        return paymentsService.processRefund();
    }
}
