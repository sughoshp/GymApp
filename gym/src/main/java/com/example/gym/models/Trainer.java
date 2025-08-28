package com.example.gym.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Trainer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String specialization;
    private String contactInfo;
    private String experienceLevel;
    private String availability;
    private String certifications;
    private String profilePictureUrl;
    private String bio;

    @OneToMany(mappedBy = "trainer")
    private List<Classes> classes; // Assuming a trainer can have multiple classes, this should be a List<Classes> in a real-world scenario
}
