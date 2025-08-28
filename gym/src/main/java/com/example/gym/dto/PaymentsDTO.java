package com.example.gym.dto;

import jakarta.persistence.Column;
import lombok.Data;

import java.util.UUID;

@Data
public class PaymentsDTO {
    private int id;
    private String paymentMethod; // e.g., "Credit Card", "Cash", "Online Transfer"
    private long amount;
    private String status; // e.g., "Pending", "Completed", "Failed"

    @Column(unique = true, nullable = false, updatable = false)
    private String transactionId = UUID.randomUUID().toString(); // Generate UUID in code

    private String date; // Date of the payment
    private Integer membershipsID;
    private Integer bookingsID;
}
