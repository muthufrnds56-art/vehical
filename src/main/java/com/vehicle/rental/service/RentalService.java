package com.vehicle.rental.service;

import com.vehicle.rental.entity.AppUser;
import com.vehicle.rental.entity.Rental;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface RentalService {
    Map<String, Object> quote(Long vehicleId, LocalDate pickup, LocalDate ret);
    Rental book(AppUser customer, Long vehicleId, LocalDate pickup, LocalDate ret, String pickupLocation, String returnLocation);
    Rental approve(Long rentalId);
    Rental reject(Long rentalId);
    Rental cancel(Long rentalId, AppUser actor);
    Rental pickup(Long rentalId, String condition, AppUser staff);
    Rental returnVehicle(Long rentalId, LocalDate actualReturn, String condition, String fuelLevel, String damageDetails, java.math.BigDecimal additionalCharges);
    Rental find(Long id);
    List<Rental> all();
    List<Rental> forCustomer(AppUser customer);
}
