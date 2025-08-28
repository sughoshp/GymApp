package com.example.gym.services;

import com.example.gym.models.Payments;
import com.example.gym.repository.PaymentsRepo;
import com.example.gym.security.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentsService {
    // This service will handle payment-related operations
    private final PaymentsRepo paymentsRepo;
    private final AuthService authService;


    public String processPayment() {

//        Payments payments = authService.getCurrentUser().getPayments();
//        return paymentsRepo
        return "Payment processed successfully";
    }

    public String processRefund() {
        // This method will handle the refund processing
        // For now, we will return a success message as a placeholder
        return "Refund processed successfully";
    }
}
