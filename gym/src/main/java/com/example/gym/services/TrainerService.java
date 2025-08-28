package com.example.gym.services;

import com.example.gym.models.Classes;
import com.example.gym.models.Trainer;
import com.example.gym.repository.ClassesRepo;
import com.example.gym.repository.TrainerRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TrainerService {

     private final TrainerRepo trainerRepo;
     private final ClassesRepo classesRepo;

    public List<Trainer> getAllTrainers() {
        return trainerRepo.findAll();
    }
    public Trainer getTrainerDetails(int trainerId) {
        // This method will return the details of a specific trainer by their ID
        Optional<Trainer> trainer = trainerRepo.findById(trainerId);
        return trainer.orElse(null);
    }
    public List<Classes> getTrainerClasses(int trainerId) {
        Optional<Trainer> trainer = trainerRepo.findById(trainerId);
        return trainer.map(Trainer::getClasses).orElse(null);
    }
    public String getTrainerBookings(int trainerId) {
        // This method will return a list of bookings made with a specific trainer
        return "Bookings made with trainer with ID: " + trainerId;
    }
    public String getTrainerAvailability(int trainerId) {
        // This method will return the availability of a specific trainer
        return "Availability of trainer with ID: " + trainerId;
    }

    public String createTrainer(String trainerDetails) {
        // This method will handle the creation of a new trainer
        // For now, we will return a success message as a placeholder
        return "Trainer created successfully with details: " + trainerDetails;
    }
    public String updateTrainerDetails(String updatedTrainerDetails) {
        // This method will handle the update of trainer details
        // For now, we will return a success message as a placeholder
        return "Trainer updated successfully with details: " + updatedTrainerDetails;
    }


    public String addClassToTrainer(int trainerId, int classId) {
        Classes thisclass = classesRepo.findById(classId)
                .orElseThrow(() -> new IllegalArgumentException("Class with ID " + classId + " does not exist"));
        Trainer trainer = trainerRepo.findById(trainerId)
                .orElseThrow(() -> new IllegalArgumentException("Trainer with ID " + trainerId + " does not exist"));
        List<Classes> classesList = trainer.getClasses();
        classesList.add(thisclass);
        trainer.setClasses(classesList);
        trainerRepo.save(trainer);
        return "Class with ID " + classId + " added to trainer with ID " + trainerId;
    }
}
