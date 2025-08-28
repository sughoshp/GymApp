package com.example.gym.models;

import com.example.gym.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@AllArgsConstructor
@Data
@NoArgsConstructor
public class Bookings {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String status;

    @ManyToMany(mappedBy = "bookings")
    private List<Userinfo> users;


    @ManyToMany
    @JoinTable(
        name = "bookings_classes",
        joinColumns = @JoinColumn(name = "bookings_id"),
        inverseJoinColumns = @JoinColumn(name = "classes_id")
    )
    private List<Classes> classes; // Reference to the Classes entity

    @OneToOne
    @JoinColumn(name = "payments_id", unique = true)
    private Payments payments;
}
