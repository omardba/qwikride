package com.qwikride.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Represents a bike in the QwikRide fleet.
 */
@Entity
@Table(name = "bikes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bike {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Unique bike code (e.g. QR-001) */
    @Column(nullable = false, unique = true)
    private String code;

    /** Model name (e.g. Trek FX3, Giant Escape) */
    @Column(nullable = false)
    private String model;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    /** Physical location or dock station */
    @Column(nullable = false)
    private String location;

    public enum Status {
        AVAILABLE,
        RENTED,
        MAINTENANCE
    }
}
