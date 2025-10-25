package com.example.vehicle_service.controller;

import com.example.vehicle_service.model.Vehicle;
import com.example.vehicle_service.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "*")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    // create/save
    @PostMapping
    public ResponseEntity<Vehicle> createVehicle(@RequestBody Vehicle vehicle) {
        Vehicle saved = vehicleService.saveVehicle(vehicle);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // get all
    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles() {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    // get by id (service id)
    @GetMapping("{id}")
    public ResponseEntity<Vehicle> getVehicleById(@PathVariable("id") Long id) {
        return vehicleService.getVehicleById(id)
                .map(v -> new ResponseEntity<>(v, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Q1: retrieve list of all vehicles serviced in a specific year
    // Endpoint: GET /api/vehicles/year/{year}
    @GetMapping("/year/{year}")
    public ResponseEntity<List<Vehicle>> getVehiclesByYear(@PathVariable("year") Integer year) {
        List<Vehicle> list = vehicleService.getVehiclesByServiceYear(year);
        return ResponseEntity.ok(list);
    }

    // Q2: retrieve only the vehicle type given the service ID
    // Endpoint: GET /api/vehicles/{serviceId}/type
    @GetMapping("/{serviceId}/type")
    public ResponseEntity<Map<String, String>> getVehicleTypeByServiceId(@PathVariable("serviceId") Long serviceId) {
        Optional<String> typeOpt = vehicleService.getVehicleTypeByServiceId(serviceId);
        if (typeOpt.isPresent()) {
            Map<String, String> res = new HashMap<>();
            res.put("serviceId", String.valueOf(serviceId));
            res.put("vehicleType", typeOpt.get());
            return ResponseEntity.ok(res);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Collections.singletonMap("error", "Service record not found"));
        }
    }

    // Q3: delete all vehicle service records for a given year
    // Endpoint: DELETE /api/vehicles/year/{year}
    @DeleteMapping("/year/{year}")
    public ResponseEntity<Map<String, Object>> deleteVehiclesByYear(@PathVariable("year") Integer year) {
        int deleted = vehicleService.deleteVehiclesByServiceYear(year);
        Map<String, Object> resp = new HashMap<>();
        resp.put("serviceYear", year);
        resp.put("deletedCount", deleted);
        return ResponseEntity.ok(resp);
    }

    // optional: delete by id
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteById(@PathVariable("id") Long id) {
        vehicleService.deleteById(id);
        return ResponseEntity.ok("Deleted serviceId: " + id);
    }
}
