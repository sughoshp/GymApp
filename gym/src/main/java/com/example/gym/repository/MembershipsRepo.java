package com.example.gym.repository;

import com.example.gym.models.Memberships;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembershipsRepo extends JpaRepository<Memberships, Integer> {

}
