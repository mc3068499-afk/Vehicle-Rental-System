package com.vehiclerental.vehiclerental.controller;

import com.vehiclerental.vehiclerental.models.Rental;
import com.vehiclerental.vehiclerental.service.RentalService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @GetMapping
    public ResponseEntity<List<Rental>> getAllRentals() {
        return ResponseEntity.ok(rentalService.getAllRentals());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Rental> getRentalById(@PathVariable Long id) {
        return ResponseEntity.ok(rentalService.getRentalById(id));
    }

    // POST /api/rentals?customerId=1&carId=2&rentalDate=2026-07-05
    @PostMapping
    public ResponseEntity<Rental> createRental(@RequestParam Long customerId,
                                               @RequestParam Long carId,
                                               @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate rentalDate) {
        Rental rental = rentalService.createRental(customerId, carId, rentalDate);
        return ResponseEntity.status(HttpStatus.CREATED).body(rental);
    }

    // PUT /api/rentals/1/return?returnDate=2026-07-10
    @PutMapping("/{id}/return")
    public ResponseEntity<Rental> returnCar(@PathVariable Long id,
                                            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate returnDate) {
        return ResponseEntity.ok(rentalService.returnCar(id, returnDate));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRental(@PathVariable Long id) {
        rentalService.deleteRental(id);
        return ResponseEntity.noContent().build();
    }
}