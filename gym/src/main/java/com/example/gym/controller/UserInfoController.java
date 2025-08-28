package com.example.gym.controller;

import com.example.gym.dto.UserInfoDTO;
import com.example.gym.models.Userinfo;
import com.example.gym.services.UserInfoService;
import com.example.gym.user.User;
import com.example.gym.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserInfoController {

    private final UserInfoService userInfoService;
    private final UserRepository userRepository;


    @GetMapping("/get")
    public ResponseEntity<UserInfoDTO> getUserInfo(@RequestParam Integer userId) {
        // Logic to retrieve user information
        return userInfoService.getUserInfo(userId);
    }

    @GetMapping("/getall")
    public ResponseEntity<List<Userinfo>> getAllUserInfo() {
        // Logic to retrieve all user information
        List<Userinfo> userInfos = userInfoService.getAllUserInfo();
        return ResponseEntity.ok(userInfos);
    }

    @PostMapping("/get-memberships")
    public ResponseEntity<String> addMembership(@RequestParam Integer userId,
                                                @RequestParam Integer membershipId, @RequestParam Integer planValidity) {
        return userInfoService.addMembership(userId, membershipId, planValidity);
    }

}
