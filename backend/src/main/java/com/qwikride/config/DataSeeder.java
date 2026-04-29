package com.qwikride.config;

import com.qwikride.entity.Bike;
import com.qwikride.repository.BikeRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Seeds the database with sample data on startup.
 * Only runs in development (H2) mode.
 */
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private final BikeRepository bikeRepository;

    @Override
    public void run(String... args) {
        if (bikeRepository.count() == 0) {
            log.info("Seeding sample bikes...");

            List<Bike> bikes = List.of(
                Bike.builder().code("QR-001").model("Trek FX 3").status(Bike.Status.AVAILABLE).location("Central Station").build(),
                Bike.builder().code("QR-002").model("Giant Escape 3").status(Bike.Status.AVAILABLE).location("City Hall").build(),
                Bike.builder().code("QR-003").model("Cannondale Quick 5").status(Bike.Status.AVAILABLE).location("University Campus").build(),
                Bike.builder().code("QR-004").model("Specialized Sirrus").status(Bike.Status.MAINTENANCE).location("East Dock").build(),
                Bike.builder().code("QR-005").model("Scott Sub Cross").status(Bike.Status.AVAILABLE).location("Waterfront Park").build(),
                Bike.builder().code("QR-006").model("Trek FX 1").status(Bike.Status.AVAILABLE).location("Shopping Mall").build()
            );

            bikeRepository.saveAll(bikes);
            log.info("Seeded {} bikes successfully.", bikes.size());
        }
    }
}
