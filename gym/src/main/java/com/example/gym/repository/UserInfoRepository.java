package com.example.gym.repository;

import com.example.gym.models.Userinfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserInfoRepository extends JpaRepository<Userinfo, Integer> {
}
