package com.qwikride.service;

import com.qwikride.dto.BikeDto;
import com.qwikride.entity.Bike;
import com.qwikride.repository.BikeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Business logic for bike management.
 */
@Service
@RequiredArgsConstructor
public class BikeService {

    private final BikeRepository bikeRepository;

    /**
     * Retrieve all bikes in the fleet.
     */
    public List<BikeDto.BikeResponse> getAllBikes() {
        return bikeRepository.findAll()
                .stream()
                .map(BikeDto.BikeResponse::new)
                .collect(Collectors.toList());
    }

    /**
     * Add a new bike to the fleet. (Operator only)
     */
    public BikeDto.BikeResponse addBike(BikeDto.CreateBikeRequest request) {
        if (bikeRepository.existsByCode(request.getCode())) {
            throw new IllegalArgumentException("Bike code already exists: " + request.getCode());
        }

        Bike bike = Bike.builder()
                .code(request.getCode())
                .model(request.getModel())
                .status(Bike.Status.AVAILABLE)
                .location(request.getLocation())
                .build();

        return new BikeDto.BikeResponse(bikeRepository.save(bike));
    }

    /**
     * Update a bike's status. (Operator only)
     */
    public BikeDto.BikeResponse updateBikeStatus(Long bikeId, BikeDto.UpdateStatusRequest request) {
        Bike bike = bikeRepository.findById(bikeId)
                .orElseThrow(() -> new IllegalArgumentException("Bike not found with id: " + bikeId));

        bike.setStatus(request.getStatus());
        return new BikeDto.BikeResponse(bikeRepository.save(bike));
    }
}
