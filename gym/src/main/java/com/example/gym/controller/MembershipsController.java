package com.example.gym.controller;

import com.example.gym.models.Memberships;
import com.example.gym.services.MembershipsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/memberships")
@RequiredArgsConstructor
public class MembershipsController {

    private final MembershipsService membershipsService;

    @PostMapping("/add")
    public ResponseEntity<String> addMembership(@RequestBody Memberships membership) {
        // Logic to add a membership
        return membershipsService.addMembership(membership);
    }

    @GetMapping("/list")
    public ResponseEntity<List<Memberships>> listMemberships() {
        // Logic to list all memberships
        return membershipsService.listMemberships();
    }

    @GetMapping("/details")
    public ResponseEntity<Memberships> getMembershipDetails(@RequestParam Integer membershipId) {
        // Logic to get details of a specific membership
        return membershipsService.getMembershipDetails(membershipId);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteMembership(@RequestParam Integer membershipId) {
        // Logic to delete a membership
        return membershipsService.deleteMembership(membershipId);
    }
    @PutMapping("/update")
    public ResponseEntity<String> updateMembership(@RequestParam Integer membershipId, @RequestBody Memberships membershipDetails) {
        // Logic to update a membership
        return membershipsService.updateMembership(membershipId, membershipDetails);
    }
}
