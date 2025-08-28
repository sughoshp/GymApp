package com.example.gym.models;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class TrainerSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    private Trainer trainer;

    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String description;
}