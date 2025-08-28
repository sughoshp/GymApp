package com.example.gym.services;

import com.example.gym.models.Memberships;
import com.example.gym.repository.MembershipsRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MembershipsService {

    private final MembershipsRepo membershipsRepo;


    public ResponseEntity<String> addMembership(Memberships membership) {
        // Logic to add a membership
        membershipsRepo.save(membership);
        return ResponseEntity.status(HttpStatus.CREATED).body("Succesfully added");
    }

    public ResponseEntity<List<Memberships>> listMemberships() {
        // Logic to list all memberships
        List<Memberships> memberships = membershipsRepo.findAll();
        if (memberships.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(memberships);
    }

    public ResponseEntity<Memberships> getMembershipDetails(Integer membershipId) {
        return membershipsRepo.findById(membershipId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    public ResponseEntity<String> deleteMembership(Integer membershipId) {
        if (membershipsRepo.existsById(membershipId)){
                    membershipsRepo.deleteById(membershipId);
                    return ResponseEntity.ok("Membership with ID-> " + membershipId + " deleted successfully");
                }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Membership with ID-> " + membershipId + " not found");
    }

    public ResponseEntity<String> updateMembership(Integer membershipId, Memberships membershipDetails) {
        return membershipsRepo.findById(membershipId)
                .map(membership -> {
                    membership.setDetails(membershipDetails); // Assuming Memberships has a setDetails method
                    membershipsRepo.save(membership);
                    return ResponseEntity.ok("Membership updated successfully");
                }
                ).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Membership with ID-> " + membershipId + " not found"));
    }
}
