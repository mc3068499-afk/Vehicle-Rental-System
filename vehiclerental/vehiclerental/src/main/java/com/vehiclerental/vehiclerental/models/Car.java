package com.vehiclerental.vehiclerental.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "cars")
@Getter
@Setter
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String brand;

    @NotBlank
    private String model;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String plateNumber;

    @NotNull
    @Column(nullable = false)
    private Double pricePerDay;

    @Column(nullable = false)
    private String status; // "AVAILABLE", "RENTED", "MAINTENANCE"
}