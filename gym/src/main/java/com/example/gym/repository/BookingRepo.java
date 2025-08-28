package com.example.gym.repository;

import com.example.gym.models.Bookings;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepo extends JpaRepository<Bookings, Integer> {
}
