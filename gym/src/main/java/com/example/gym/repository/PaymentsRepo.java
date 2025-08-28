package com.example.gym.repository;

import com.example.gym.models.Payments;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentsRepo extends JpaRepository<Payments, Integer> {
}
