package com.example.gym.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Memberships {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int membershipId;
    private String membershipType;
    private String description;
    private String status;
    private long price;

    @OneToMany(mappedBy = "membership", cascade = CascadeType.ALL)
    private List<Userinfo> usersList;

    @OneToOne(mappedBy = "memberships", cascade = CascadeType.ALL)
    private Payments payments; // Reference to the Payments entity

    public void setDetails(Memberships membershipDetails) {
        this.status = membershipDetails.status;
        this.price = membershipDetails.price;
        this.membershipType = membershipDetails.membershipType;
        this.description = membershipDetails.description;
    }
}
