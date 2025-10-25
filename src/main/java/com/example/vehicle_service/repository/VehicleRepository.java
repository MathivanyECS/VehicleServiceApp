package com.example.vehicle_service.repository;

import com.example.vehicle_service.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

import org.springframework.transaction.annotation.Transactional;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // 1. Find all vehicles by serviceYear
    List<Vehicle> findByServiceYear(Integer serviceYear);

    // 2. Return only vehicleType for a given serviceId
    // Using projection via JPQL to return a String
    @Query("SELECT v.vehicleType FROM Vehicle v WHERE v.serviceId = :serviceId")
    Optional<String> findVehicleTypeByServiceId(@Param("serviceId") Long serviceId);

    // 3. Delete all vehicle records for a given year
    @Transactional
    @Modifying
    @Query("DELETE FROM Vehicle v WHERE v.serviceYear = :serviceYear")
    int deleteByServiceYear(@Param("serviceYear") Integer serviceYear);
}
