package com.qwikride.controller;

import com.qwikride.dto.BikeDto;
import com.qwikride.service.BikeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST endpoints for bike management.
 *
 * GET  /api/bikes           — All authenticated users
 * POST /api/bikes           — OPERATOR only
 * PUT  /api/bikes/{id}/status — OPERATOR only
 */
@RestController
@RequestMapping("/api/bikes")
@RequiredArgsConstructor
public class BikeController {

    private final BikeService bikeService;

    @GetMapping
    public ResponseEntity<List<BikeDto.BikeResponse>> getAllBikes() {
        return ResponseEntity.ok(bikeService.getAllBikes());
    }

    @PostMapping
    public ResponseEntity<BikeDto.BikeResponse> addBike(
            @Valid @RequestBody BikeDto.CreateBikeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bikeService.addBike(request));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<BikeDto.BikeResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody BikeDto.UpdateStatusRequest request) {
        return ResponseEntity.ok(bikeService.updateBikeStatus(id, request));
    }
}
