package com.qwikride.repository;

import com.qwikride.entity.Rental;
import com.qwikride.entity.User;
import com.qwikride.entity.Bike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RentalRepository extends JpaRepository<Rental, Long> {

    /** All rentals for a specific rider */
    List<Rental> findByRiderOrderByStartTimeDesc(User rider);

    /** Find an active rental for a specific bike */
    Optional<Rental> findByBikeAndActiveTrue(Bike bike);

    /** Check if a rider already has an active rental */
    boolean existsByRiderAndActiveTrue(User rider);
}
