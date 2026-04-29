package com.qwikride.dto;

import com.qwikride.entity.Rental;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * DTOs for Rental endpoints.
 */
public class RentalDto {

    // ──────────────────────────────────────────
    // Rental Response
    // ──────────────────────────────────────────
    @Data
    public static class RentalResponse {
        private Long id;
        private Long bikeId;
        private String bikeCode;
        private String bikeModel;
        private String bikeLocation;
        private LocalDateTime startTime;
        private LocalDateTime endTime;
        private boolean active;

        public RentalResponse(Rental rental) {
            this.id = rental.getId();
            this.bikeId = rental.getBike().getId();
            this.bikeCode = rental.getBike().getCode();
            this.bikeModel = rental.getBike().getModel();
            this.bikeLocation = rental.getBike().getLocation();
            this.startTime = rental.getStartTime();
            this.endTime = rental.getEndTime();
            this.active = rental.isActive();
        }
    }
}
