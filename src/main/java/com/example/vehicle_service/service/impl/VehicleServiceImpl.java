package com.example.vehicle_service.service.impl;

import com.example.vehicle_service.model.Vehicle;
import com.example.vehicle_service.repository.VehicleRepository;
import com.example.vehicle_service.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository repo;

    @Override
    public Vehicle saveVehicle(Vehicle vehicle) {
        return repo.save(vehicle);
    }

    @Override
    public List<Vehicle> getAllVehicles() {
        return repo.findAll();
    }

    @Override
    public List<Vehicle> getVehiclesByServiceYear(Integer serviceYear) {
        return repo.findByServiceYear(serviceYear);
    }

    @Override
    public Optional<String> getVehicleTypeByServiceId(Long serviceId) {
        return repo.findVehicleTypeByServiceId(serviceId);
    }

    @Override
    public int deleteVehiclesByServiceYear(Integer serviceYear) {
        return repo.deleteByServiceYear(serviceYear);
    }

    @Override
    public Optional<Vehicle> getVehicleById(Long id) {
        return repo.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
