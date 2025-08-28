package com.example.gym.controller;

import com.example.gym.models.Classes;
import com.example.gym.models.Trainer;
import com.example.gym.services.TrainerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trainer")
@RequiredArgsConstructor
public class TrainerController {

    // This class will handle trainer-related operations

    private final TrainerService trainerService;

    @GetMapping("all")
    public List<Trainer> getAllTrainers() {
        return trainerService.getAllTrainers();
    }
    @GetMapping("details")
    public Trainer getTrainerDetails(@RequestParam int trainerId) {
        // This method will return the details of a specific trainer by their ID
        return trainerService.getTrainerDetails(trainerId);
    }
    @GetMapping("classes")
    public List<Classes> getTrainerClasses(@RequestParam int trainerId) {
        return trainerService.getTrainerClasses(trainerId);
    }
    @GetMapping("add-class")
    public String addClassToTrainer(@RequestParam int trainerId, @RequestParam int classId) {
        // This method will handle the addition of a class to a specific trainer
        return trainerService.addClassToTrainer(trainerId, classId);
    }
    @GetMapping("bookings")
    public String getTrainerBookings(@RequestParam int trainerId) {
        // This method will return a list of bookings made with a specific trainer
        return trainerService.getTrainerBookings(trainerId);
    }
    @GetMapping("availability")
    public String getTrainerAvailability(@RequestParam int trainerId) {
        // This method will return the availability of a specific trainer
        return trainerService.getTrainerAvailability(trainerId);
    }
    @PostMapping("create")
    public String createTrainer(@RequestBody String trainerDetails) {
        // This method will handle the creation of a new trainer
        // For now, we will return a success message as a placeholder
        return trainerService.createTrainer(trainerDetails);
    }
    @PutMapping("update")
    public String updateTrainerDetails(@RequestBody String updatedTrainerDetails) {
        // This method will handle the update of trainer details
        // For now, we will return a success message as a placeholder
        return trainerService.updateTrainerDetails(updatedTrainerDetails);
    }
}
