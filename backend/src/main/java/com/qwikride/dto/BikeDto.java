package com.qwikride.dto;

import com.qwikride.entity.Bike;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * DTOs for Bike endpoints.
 */
public class BikeDto {

    // ──────────────────────────────────────────
    // Create Bike Request (Operator only)
    // ──────────────────────────────────────────
    @Data
    public static class CreateBikeRequest {

        @NotBlank(message = "Bike code is required")
        private String code;

        @NotBlank(message = "Model is required")
        private String model;

        @NotBlank(message = "Location is required")
        private String location;
    }

    // ──────────────────────────────────────────
    // Update Status Request (Operator only)
    // ──────────────────────────────────────────
    @Data
    public static class UpdateStatusRequest {

        @NotNull(message = "Status is required")
        private Bike.Status status;
    }

    // ──────────────────────────────────────────
    // Bike Response
    // ──────────────────────────────────────────
    @Data
    public static class BikeResponse {
        private Long id;
        private String code;
        private String model;
        private String status;
        private String location;

        public BikeResponse(Bike bike) {
            this.id = bike.getId();
            this.code = bike.getCode();
            this.model = bike.getModel();
            this.status = bike.getStatus().name();
            this.location = bike.getLocation();
        }
    }
}
