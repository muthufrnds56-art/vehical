package com.vehicle.rental.service;

import com.vehicle.rental.entity.Enums;
import com.vehicle.rental.entity.Vehicle;
import java.math.BigDecimal;
import java.util.List;

public interface VehicleService {
    List<Vehicle> search(String q, Enums.VehicleType type, Enums.FuelType fuel, Enums.Transmission transmission,
                         Enums.VehicleStatus status, String location, BigDecimal minPrice, BigDecimal maxPrice);
    Vehicle find(Long id);
    Vehicle save(Vehicle vehicle);
    void markInactive(Long id);
    void updateStatus(Long id, Enums.VehicleStatus status);
}
