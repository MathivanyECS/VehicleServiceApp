package com.example.vehicle_service.service;

import com.example.vehicle_service.model.Vehicle;

import java.util.List;
import java.util.Optional;

public interface VehicleService {
    Vehicle saveVehicle(Vehicle vehicle);
    List<Vehicle> getAllVehicles();
    List<Vehicle> getVehiclesByServiceYear(Integer serviceYear);     // Q1
    Optional<String> getVehicleTypeByServiceId(Long serviceId);      // Q2
    int deleteVehiclesByServiceYear(Integer serviceYear);           // Q3
    Optional<Vehicle> getVehicleById(Long id);
    void deleteById(Long id);
}
