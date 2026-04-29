package com.qwikride.controller;

import com.qwikride.dto.RentalDto;
import com.qwikride.service.RentalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST endpoints for rental management.
 * All endpoints are RIDER only (enforced in SecurityConfig).
 */
@RestController
@RequestMapping("/api/rentals")
@RequiredArgsConstructor
public class RentalController {

    private final RentalService rentalService;

    /**
     * Start renting a bike.
     * @param bikeId   ID of the bike to rent
     * @param userDetails  Injected by Spring Security from the JWT
     */
    @PostMapping("/start/{bikeId}")
    public ResponseEntity<RentalDto.RentalResponse> startRental(
            @PathVariable Long bikeId,
            @AuthenticationPrincipal UserDetails userDetails) {
        String email = userDetails.getUsername();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(rentalService.startRental(bikeId, email));
    }

    /**
     * Return a rented bike.
     */
    @PostMapping("/return/{bikeId}")
    public ResponseEntity<RentalDto.RentalResponse> returnBike(
            @PathVariable Long bikeId,
            @AuthenticationPrincipal UserDetails userDetails) {
        String email = userDetails.getUsername();
        return ResponseEntity.ok(rentalService.returnBike(bikeId, email));
    }

    /**
     * Get the authenticated rider's rental history.
     */
    @GetMapping("/my")
    public ResponseEntity<List<RentalDto.RentalResponse>> getMyRentals(
            @AuthenticationPrincipal UserDetails userDetails) {
        String email = userDetails.getUsername();
        return ResponseEntity.ok(rentalService.getMyRentals(email));
    }
}
