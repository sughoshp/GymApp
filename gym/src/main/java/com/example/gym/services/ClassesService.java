package com.example.gym.services;

import com.example.gym.models.Classes;
import com.example.gym.repository.ClassesRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClassesService {

    private final ClassesRepo classesRepo;

    public List<Classes> getAllClasses() {
        // This method will return a list of all classes
        // For now, we will return an empty list as a placeholder
        return classesRepo.findAll();
    }

    public Classes getClassDetails(int classId) {
        // This method will return the details of a specific class by its ID
        // For now, we will return a null object as a placeholder
        Optional<Classes> classDetails = classesRepo.findById(classId);
        return classDetails.orElse(null);
    }
    public String updateClassDetails(Classes updatedClass, int classId) {
        // This method will handle the update of class details
        // For now, we will return the updated class as a placeholder
        if (updatedClass == null) {
            throw new IllegalArgumentException("Updated class or class ID cannot be null");
        }
        Optional<Classes> existingClassOpt = classesRepo.findById(classId);
        if (existingClassOpt.isEmpty()) {
            throw new IllegalArgumentException("Class with ID " + classId + " does not exist");
        }
        Classes existingClass = existingClassOpt.get();
        existingClass.setName(updatedClass.getName());
        existingClass.setDescription(updatedClass.getDescription());
        existingClass.setStatus(updatedClass.getStatus());
        existingClass.setPrice(updatedClass.getPrice());
        existingClass.setTrainer(updatedClass.getTrainer());
        classesRepo.save(existingClass);

        return "Class updated successfully with ID: " + existingClass.getId();
    }
    public List<Classes> getTrainerClasses(int trainerId) {
        // This method will return a list of classes managed by a specific trainer
        // For now, we will return an empty list as a placeholder
        return List.of();
    }
    public String createClass(Classes newClass) {
        classesRepo.save(newClass);
        return "Class created successfully with name: " + newClass.getClass();
    }
}
