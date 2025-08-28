package com.example.gym.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@AllArgsConstructor
@Data
@NoArgsConstructor
public class Payments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String paymentMethod; // e.g., "Credit Card", "Cash", "Online Transfer"
    private long amount;
    private String status; // e.g., "Pending", "Completed", "Failed"

    @Column(unique = true, nullable = false, updatable = false)
    private String transactionId = UUID.randomUUID().toString(); // Generate UUID in code

    private String date; // Date of the payment

//    removed relation with User
    @OneToOne
    @JoinColumn(name = "membership_id", unique = true)
    private Memberships memberships;

    @OneToOne(mappedBy = "payments", cascade = CascadeType.ALL)
    private Bookings bookings;
}
