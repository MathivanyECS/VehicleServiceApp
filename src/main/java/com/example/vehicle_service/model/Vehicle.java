package com.example.vehicle_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "vehicles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long serviceId;      // primary key representing service record id

    @Column(nullable = false)
    private String vehicleNumber; // registration number (optional)

    @Column(nullable = false)
    private String vehicleType;   // e.g., Car, Van, Truck, Bike

    @Column(nullable = false)
    private Integer serviceYear;  // e.g., 2023

    @Column(length = 500)
    private String serviceDetails; // optional description
}
