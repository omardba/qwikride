package com.qwikride.service;

import com.qwikride.dto.RentalDto;
import com.qwikride.entity.Bike;
import com.qwikride.entity.Rental;
import com.qwikride.entity.User;
import com.qwikride.repository.BikeRepository;
import com.qwikride.repository.RentalRepository;
import com.qwikride.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Business logic for rental management.
 */
@Service
@RequiredArgsConstructor
public class RentalService {

    private final RentalRepository rentalRepository;
    private final BikeRepository bikeRepository;
    private final UserRepository userRepository;

    /**
     * Start a rental for the authenticated rider.
     */
    @Transactional
    public RentalDto.RentalResponse startRental(Long bikeId, String riderEmail) {
        User rider = getUserByEmail(riderEmail);

        // Prevent a rider from having two active rentals at once
        if (rentalRepository.existsByRiderAndActiveTrue(rider)) {
            throw new IllegalStateException("You already have an active rental. Please return your current bike first.");
        }

        Bike bike = bikeRepository.findById(bikeId)
                .orElseThrow(() -> new IllegalArgumentException("Bike not found with id: " + bikeId));

        if (bike.getStatus() != Bike.Status.AVAILABLE) {
            throw new IllegalStateException("Bike is not available. Current status: " + bike.getStatus());
        }

        // Mark bike as rented
        bike.setStatus(Bike.Status.RENTED);
        bikeRepository.save(bike);

        // Create rental record
        Rental rental = Rental.builder()
                .rider(rider)
                .bike(bike)
                .startTime(LocalDateTime.now())
                .active(true)
                .build();

        return new RentalDto.RentalResponse(rentalRepository.save(rental));
    }

    /**
     * Return a rented bike and close the rental.
     */
    @Transactional
    public RentalDto.RentalResponse returnBike(Long bikeId, String riderEmail) {
        Bike bike = bikeRepository.findById(bikeId)
                .orElseThrow(() -> new IllegalArgumentException("Bike not found with id: " + bikeId));

        Rental rental = rentalRepository.findByBikeAndActiveTrue(bike)
                .orElseThrow(() -> new IllegalStateException("No active rental found for this bike."));

        // Verify that the returning rider is the one who rented it
        if (!rental.getRider().getEmail().equals(riderEmail)) {
            throw new IllegalStateException("You did not rent this bike.");
        }

        // Close the rental
        rental.setEndTime(LocalDateTime.now());
        rental.setActive(false);
        rentalRepository.save(rental);

        // Make bike available again
        bike.setStatus(Bike.Status.AVAILABLE);
        bikeRepository.save(bike);

        return new RentalDto.RentalResponse(rental);
    }

    /**
     * Retrieve all rentals for the authenticated rider.
     */
    public List<RentalDto.RentalResponse> getMyRentals(String riderEmail) {
        User rider = getUserByEmail(riderEmail);
        return rentalRepository.findByRiderOrderByStartTimeDesc(rider)
                .stream()
                .map(RentalDto.RentalResponse::new)
                .collect(Collectors.toList());
    }

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + email));
    }
}
