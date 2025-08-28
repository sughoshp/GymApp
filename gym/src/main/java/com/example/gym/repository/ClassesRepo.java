package com.example.gym.repository;

import com.example.gym.models.Classes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassesRepo extends JpaRepository<Classes, Integer> {

    // Custom query methods can be added here if needed
    // For example, to find classes by a specific attribute:
    // List<Classes> findBySomeAttribute(String attribute);
}
