package com.example.gym.controller;

import com.example.gym.dto.BookingsDTO;
import com.example.gym.models.Bookings;
import com.example.gym.services.BookingsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingsController {

    private final BookingsService bookingsService;

    @GetMapping("/show-bookings") //This will give all the booking of the current user
    public ResponseEntity<List<BookingsDTO>> getAllBookings() {
        return ResponseEntity.ok(bookingsService.getAllBookings());

    }


    @GetMapping("/ID/{id}")
    public Bookings getBookingById(@PathVariable int id) {
        return bookingsService.getBookingById(id);
    }

    @PostMapping
    public BookingsDTO createBooking(@RequestParam List<Integer> classId) {
        Bookings bookings = new Bookings();
        return bookingsService.createBooking(bookings,classId);
    }

    @PutMapping("/{id}")
    public Bookings updateBooking(@PathVariable int id, @RequestBody Bookings booking) {
        return bookingsService.updateBooking(id, booking);
    }

    @DeleteMapping("/{id}")
    public void deleteBooking(@PathVariable int id) {
        bookingsService.deleteBooking(id);
    }

}
