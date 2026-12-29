package com.vehicle.rental.service.impl;

import com.vehicle.rental.entity.Enums;
import com.vehicle.rental.entity.Vehicle;
import com.vehicle.rental.exception.VehicleNotFoundException;
import com.vehicle.rental.repository.VehicleRepository;
import com.vehicle.rental.service.VehicleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class VehicleServiceImpl implements VehicleService {
    private final VehicleRepository vehicles;

    public VehicleServiceImpl(VehicleRepository vehicles) {
        this.vehicles = vehicles;
    }

    @Override
    public List<Vehicle> search(String q, Enums.VehicleType type, Enums.FuelType fuel, Enums.Transmission transmission,
                                Enums.VehicleStatus status, String location, BigDecimal minPrice, BigDecimal maxPrice) {
        return vehicles.search(blankToNull(q), type, fuel, transmission, status, blankToNull(location), minPrice, maxPrice);
    }

    @Override
    public Vehicle find(Long id) {
        return vehicles.findById(id).orElseThrow(() -> new VehicleNotFoundException(id));
    }

    @Override
    @Transactional
    public Vehicle save(Vehicle vehicle) {
        vehicle.updatedAt = LocalDateTime.now();
        if (vehicle.imageUrl == null || vehicle.imageUrl.trim().isEmpty()) {
            vehicle.imageUrl = "https://images.unsplash.com/photo-1549924231-f129b911e442?auto=format&fit=crop&w=1200&q=80";
        }
        return vehicles.save(vehicle);
    }

    @Override
    @Transactional
    public void markInactive(Long id) {
        updateStatus(id, Enums.VehicleStatus.INACTIVE);
    }

    @Override
    @Transactional
    public void updateStatus(Long id, Enums.VehicleStatus status) {
        Vehicle vehicle = find(id);
        vehicle.status = status;
        vehicle.updatedAt = LocalDateTime.now();
        vehicles.save(vehicle);
    }

    private String blankToNull(String value) {
        return value == null || value.trim().isEmpty() ? null : value;
    }
}
