package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Booking;
import com.example.demo.repository.BookingRepository;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")

public class BookingController {

    @Autowired
    private BookingRepository repo;

    // GET all bookings
    @GetMapping
    public List<Booking> getAll() {
        return repo.findAll();
    }

    // POST booking
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Booking booking) {
    if (repo.existsBySlot(booking.getSlot())) {
        return ResponseEntity
            .badRequest()
            .body("Slot already booked ❌");
    }

    Booking saved = repo.save(booking);
    return ResponseEntity.ok(saved);
    }

    // DELETE booking
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}

