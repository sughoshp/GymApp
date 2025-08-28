package com.example.gym.services;

import com.example.gym.dto.UserInfoDTO;
import com.example.gym.models.Memberships;
import com.example.gym.models.Userinfo;
import com.example.gym.repository.MembershipsRepo;
import com.example.gym.repository.UserInfoRepository;
import com.example.gym.user.User;
import com.example.gym.user.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserInfoService {

    private final UserInfoRepository userInfoRepository;
    private final UserRepository userRepository;
    private final MembershipsRepo membershipsRepo;

    private static final Logger log = LoggerFactory.getLogger(UserInfoService.class);
    // This service can contain methods to handle user information logic
    // For example, methods to add, update, or retrieve user information

//    public ResponseEntity<String> addUserInfo(Userinfo userInfo, Integer userId) {
//        // Logic to add user information
//        log.info("{}/nUser information added for user ID: {}", userInfo, userId);
//        Optional<User> user = userRepository.findById(userId);
//        if (user.isEmpty()) {
//            log.error("User not found with ID: {}", userId);
//            return ResponseEntity.badRequest().body("User not found with ID: " + userId);
//        }
//        User existingUser = user.get();
//        userInfo.setId(existingUser.getId());
//        userInfo.setUser(existingUser);
//        userInfoRepository.save(userInfo);
//        return ResponseEntity.ok("User information added: " + userInfo);
//    }

    public ResponseEntity<UserInfoDTO> getUserInfo(Integer userId) {
        // Logic to retrieve user information
        Optional<Userinfo> userInfo = userInfoRepository.findById(userId);
        if (userInfo.isEmpty()) {
            log.error("User information not found for user ID: {}", userId);
            return ResponseEntity.notFound().build();
        }
        Userinfo info = userInfo.get();
        log.info("Retrieved user information for user ID: {}", userId);
        UserInfoDTO userInfoDTO = mapToDTO(info);
        return ResponseEntity.ok(userInfoDTO);
    }
    public UserInfoDTO mapToDTO(Userinfo userinfo) {
        UserInfoDTO userInfodto = new UserInfoDTO();
        userInfodto.setId(userinfo.getId());
        userInfodto.setAge(userinfo.getAge());
        userInfodto.setHeight(userinfo.getHeight());
        userInfodto.setCurrentWeight(userinfo.getCurrentWeight());
        userInfodto.setBmi(userinfo.getBmi());
        userInfodto.setTargetWeight(userinfo.getTargetWeight());
        userInfodto.setStartDate(userinfo.getStartDate());
        userInfodto.setEndDate(userinfo.getEndDate());
        if (userinfo.getUser() != null) {
            userInfodto.setUserId(userinfo.getUser().getId());
        }
        if (userinfo.getMembership() != null) {
            userInfodto.setMembershipId(userinfo.getMembership().getMembershipId());
        }
        if (userinfo.getBookings() != null) {
            userInfodto.setBookingIds(
                    userinfo.getBookings().stream()
                            .map(b -> b.getId())
                            .toList()
            );
        }
        return userInfodto;
    }

    public List<Userinfo> getAllUserInfo() {
        // Logic to retrieve all user information
        log.info("Retrieving all user information");
        // This is a placeholder; in a real application, you would fetch this from a database

        return userInfoRepository.findAll();
    }

    public ResponseEntity<String> addMembership(Integer userId,
                                                Integer membershipId,
                                                Integer planValidity) {
        log.info("Adding membership with ID: {} to user with ID: {}", membershipId, userId);

        Optional<Userinfo> userInfoOptional = userInfoRepository.findById(userId);
        if (userInfoOptional.isEmpty()) {
            log.error("User information not found for user ID: {}", userId);
            return ResponseEntity.badRequest().body("User information not found for user ID: " + userId);
        }
        Userinfo userInfo = userInfoOptional.get();
        Optional<Memberships> membershipOptional = membershipsRepo.findById(membershipId);
        if (membershipOptional.isEmpty()) {
            log.error("Membership not found with ID: {}", membershipId);
            return ResponseEntity.badRequest().body("Membership not found with ID: " + membershipId);
        }
        Memberships membership = membershipOptional.get();
        userInfo.setMembership(membership);
        Date startDate = new Date();
        userInfo.setStartDate(startDate);
        userInfo.setEndDate(new Date(startDate.getTime() + (planValidity * 24 * 60 * 60 * 1000L)));
        // Assuming Memberships has a constructor that takes membershipId
        userInfoRepository.save(userInfo);
        log.info("Membership with ID: {} added to user with ID: {}", membershipId, userId);
        return ResponseEntity.ok("Membership with ID: " + membershipId + " added to user with ID: " + userId);
    }
}
