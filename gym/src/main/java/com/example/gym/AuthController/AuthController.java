package com.example.gym.AuthController;


import com.example.gym.dto.LoginRequestDTO;
import com.example.gym.dto.LoginResponseDTO;
import com.example.gym.dto.SignupRequestDTO;
import com.example.gym.dto.SignupResponseDTO;
import com.example.gym.security.AuthService;
import com.example.gym.user.User;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);
    private final AuthService authService;

    @GetMapping
    public String welcome() {
        return "Welcome to the Gym Management System!";
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequest) {
        return ResponseEntity.ok(authService.login(loginRequest));
    }

    @PostMapping("/register")
    public ResponseEntity<SignupResponseDTO> signup(@RequestBody SignupRequestDTO signupRequestDTO){

        return ResponseEntity.ok(authService.signup(signupRequestDTO));
    }

//    @GetMapping("/getallUsers")
//    public ResponseEntity<List<User>> getAllUsers() {
//        return ResponseEntity.ok(authService.getAllUsers().getBody());
//    }
    @GetMapping("/current-user")
    public Integer getCurrentUser() {
        return authService.getCurrentUser();
    }

}
