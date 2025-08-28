package com.example.gym.dto;

import com.example.gym.models.Classes;
import com.example.gym.models.Payments;
import com.example.gym.models.Userinfo;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Data;

import java.util.List;

@Data
public class BookingsDTO {
    private int id;
    private List<Integer> userIds;
    private List<Integer> classesId; // Reference to the Classes entity
    private Integer paymentsId;
}
