package com.example.gym.controller;

import com.example.gym.models.Classes;
import com.example.gym.services.ClassesService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/classes")
@RequiredArgsConstructor
public class ClassesController {
    // This controller will handle requests related to gym classes
    private final ClassesService classesService;

    @GetMapping("/all-classes")
    public List<Classes> getAllClasses() {
        // This method will return a list of all classes
        // For now, we will return an empty list as a placeholder
        return classesService.getAllClasses();
    }

    @GetMapping("/class-details")
    public Classes getClassDetails(@RequestParam int classId) {
        // This method will return the details of a specific class by its ID
        // For now, we will return a null object as a placeholder
        return classesService.getClassDetails(classId);
    }
    @PutMapping("/class-details")
    public String updateClassDetails(@RequestBody Classes updatedClass, @RequestParam int classId) {
        // This method will handle the update of class details
        // For now, we will return the updated class as a placeholder
        return classesService.updateClassDetails(updatedClass, classId);
    }

    @GetMapping("/user-classes")
    public List<String> getUserClasses(int userId) {
        // This method will return a list of classes booked by a specific user
        // For now, we will return an empty list as a placeholder
        return List.of("This facility is not available yet");
    }
    @GetMapping("/trainer-classes")
    public List<String> getTrainerClasses(int trainerId) {
        // This method will return a list of classes managed by a specific trainer
        // For now, we will return an empty list as a placeholder
        return List.of("This facility is not available yet");
    }
    @PostMapping("/create-class")
    public String createClass(@RequestBody Classes newClass) {
        // This method will handle the creation of a new class
        // For now, we will return a success message as a placeholder
        return classesService.createClass(newClass);
    }

}
