package com.example.gym.repository;

import com.example.gym.models.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainerRepo extends JpaRepository<Trainer, Integer> {
}
