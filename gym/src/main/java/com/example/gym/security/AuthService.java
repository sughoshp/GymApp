package com.example.gym.security;

import com.example.gym.dto.LoginRequestDTO;
import com.example.gym.dto.LoginResponseDTO;
import com.example.gym.dto.SignupRequestDTO;
import com.example.gym.dto.SignupResponseDTO;
import com.example.gym.models.Userinfo;
import com.example.gym.repository.UserInfoRepository;
import com.example.gym.user.Role;
import com.example.gym.user.User;
import com.example.gym.user.UserRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {
    private static final Logger log = LoggerFactory.getLogger(AuthService.class);
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserInfoRepository userInfoRepository;

    public LoginResponseDTO login(LoginRequestDTO loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
        );
        User user = (User) authentication.getPrincipal();

        String token = new AuthUtil().generateToken(user);
        return new LoginResponseDTO(token, user.getId());

    }

    public SignupResponseDTO signup(SignupRequestDTO signupRequestDTO) {
        User user = userRepository.findByUsername(signupRequestDTO.getUsername()).orElse(null);
        if (user != null) {
            throw new RuntimeException("User already exists");
        }
        user = userRepository.save(User.builder()
                .username(signupRequestDTO.getUsername())
                .password(passwordEncoder.encode(signupRequestDTO.getPassword()))
                        .role(Role.USER)
                .build()
    );
        Userinfo userInfo = Userinfo.builder()
                .id(user.getId())
                .user(user)
                .build();
        userInfoRepository.save(userInfo);
        log.info("This is the userID of userinfo : {}/nand this is the userID of user : {}", userInfo.getId(),user.getId());
        return new SignupResponseDTO(user.getId(), user.getUsername());
    }

    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }
    public Integer getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof User user) {
            int userId = user.getId();
            log.warn("Current User ID: {}", userId);
            return userId;
        }
        return null; // Return null or handle as needed
    }

}
