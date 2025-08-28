package com.example.gym.models;

import com.example.gym.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Userinfo {
    @Id
    private int id;
    private int age;
    private long height;
    private long currentWeight;
    private long bmi;
    private long targetWeight;
    private Date startDate;
    private Date endDate;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    @ManyToOne
    @JoinColumn(name = "membership_id")
    private Memberships membership;

    @ManyToMany
    @JoinTable(
            name = "user_bookings",
            joinColumns = @JoinColumn(name = "userinfo_id"),
            inverseJoinColumns = @JoinColumn(name = "booking_id")
    )
    private List<Bookings> bookings;
    @Override
    public int hashCode() {
        return java.util.Objects.hash(id); // Only use unique identifier
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Userinfo userinfo = (Userinfo) o;
        return id == userinfo.id;
    }

}
