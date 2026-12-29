package com.vehicle.rental.service.impl;

import com.vehicle.rental.entity.AppUser;
import com.vehicle.rental.entity.Enums;
import com.vehicle.rental.entity.Rental;
import com.vehicle.rental.entity.Vehicle;
import com.vehicle.rental.exception.InvalidBookingException;
import com.vehicle.rental.exception.RentalNotFoundException;
import com.vehicle.rental.exception.VehicleNotAvailableException;
import com.vehicle.rental.repository.RentalRepository;
import com.vehicle.rental.repository.VehicleRepository;
import com.vehicle.rental.service.RentalService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RentalServiceImpl implements RentalService {
    private final RentalRepository rentals;
    private final VehicleRepository vehicles;
    private final BigDecimal lateFeePerDay;

    public RentalServiceImpl(RentalRepository rentals, VehicleRepository vehicles, @Value("${app.late-fee-per-day}") BigDecimal lateFeePerDay) {
        this.rentals = rentals;
        this.vehicles = vehicles;
        this.lateFeePerDay = lateFeePerDay;
    }

    @Override
    public Map<String, Object> quote(Long vehicleId, LocalDate pickup, LocalDate ret) {
        Vehicle vehicle = vehicles.findById(vehicleId).orElseThrow(() -> new IllegalArgumentException("Vehicle not found."));
        int days = validateAndDays(vehicle, pickup, ret);
        BigDecimal base = vehicle.rentPerDay.multiply(BigDecimal.valueOf(days));
        BigDecimal discount = days >= 7 ? base.multiply(new BigDecimal("0.10")) : BigDecimal.ZERO;
        BigDecimal taxable = base.subtract(discount);
        BigDecimal tax = taxable.multiply(new BigDecimal("0.18")).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = taxable.add(tax).add(vehicle.securityDeposit);
        Map<String, Object> result = new HashMap<>();
        result.put("vehicle", vehicle);
        result.put("days", days);
        result.put("base", base);
        result.put("discount", discount);
        result.put("tax", tax);
        result.put("deposit", vehicle.securityDeposit);
        result.put("total", total);
        return result;
    }

    @Override
    @Transactional
    public Rental book(AppUser customer, Long vehicleId, LocalDate pickup, LocalDate ret, String pickupLocation, String returnLocation) {
        Map<String, Object> price = quote(vehicleId, pickup, ret);
        Vehicle vehicle = (Vehicle) price.get("vehicle");
        if (rentals.existsOverlapping(vehicle, pickup, ret)) {
            throw new VehicleNotAvailableException("Sorry, this vehicle is unavailable for the selected dates.");
        }
        Rental rental = new Rental();
        rental.customer = customer;
        rental.vehicle = vehicle;
        rental.pickupDate = pickup;
        rental.returnDate = ret;
        rental.pickupLocation = pickupLocation;
        rental.returnLocation = returnLocation;
        rental.numberOfDays = (Integer) price.get("days");
        rental.baseAmount = (BigDecimal) price.get("base");
        rental.discount = (BigDecimal) price.get("discount");
        rental.tax = (BigDecimal) price.get("tax");
        rental.securityDeposit = (BigDecimal) price.get("deposit");
        rental.totalAmount = (BigDecimal) price.get("total");
        vehicle.status = Enums.VehicleStatus.BOOKED;
        vehicles.save(vehicle);
        return rentals.save(rental);
    }

    @Override @Transactional
    public Rental approve(Long rentalId) {
        Rental rental = find(rentalId);
        rental.rentalStatus = Enums.RentalStatus.CONFIRMED;
        rental.vehicle.status = Enums.VehicleStatus.BOOKED;
        return rentals.save(rental);
    }

    @Override @Transactional
    public Rental reject(Long rentalId) {
        Rental rental = find(rentalId);
        rental.rentalStatus = Enums.RentalStatus.REJECTED;
        rental.vehicle.status = Enums.VehicleStatus.AVAILABLE;
        return rentals.save(rental);
    }

    @Override @Transactional
    public Rental cancel(Long rentalId, AppUser actor) {
        Rental rental = find(rentalId);
        if (rental.rentalStatus == Enums.RentalStatus.ACTIVE || rental.rentalStatus == Enums.RentalStatus.COMPLETED) {
            throw new InvalidBookingException("Cancellation is not allowed after the rental has started.");
        }
        if (!actor.roles.contains(Enums.RoleName.ADMIN) && !rental.customer.id.equals(actor.id)) {
            throw new InvalidBookingException("You cannot cancel another customer's booking.");
        }
        rental.rentalStatus = Enums.RentalStatus.CANCELLED;
        rental.paymentStatus = rental.paymentStatus == Enums.PaymentStatus.SUCCESS ? Enums.PaymentStatus.REFUNDED : rental.paymentStatus;
        rental.vehicle.status = Enums.VehicleStatus.AVAILABLE;
        return rentals.save(rental);
    }

    @Override @Transactional
    public Rental pickup(Long rentalId, String condition, AppUser staff) {
        Rental rental = find(rentalId);
        rental.rentalStatus = Enums.RentalStatus.ACTIVE;
        rental.pickupCondition = condition;
        rental.vehicle.status = Enums.VehicleStatus.RENTED;
        return rentals.save(rental);
    }

    @Override @Transactional
    public Rental returnVehicle(Long rentalId, LocalDate actualReturn, String condition, String fuelLevel, String damageDetails, BigDecimal additionalCharges) {
        Rental rental = find(rentalId);
        rental.actualReturnDate = actualReturn == null ? LocalDate.now() : actualReturn;
        long lateDays = Math.max(0, ChronoUnit.DAYS.between(rental.returnDate, rental.actualReturnDate));
        rental.lateFee = lateFeePerDay.multiply(BigDecimal.valueOf(lateDays));
        rental.additionalCharges = additionalCharges == null ? BigDecimal.ZERO : additionalCharges;
        rental.totalAmount = rental.totalAmount.add(rental.lateFee).add(rental.additionalCharges);
        rental.returnCondition = condition;
        rental.fuelLevel = fuelLevel;
        rental.damageDetails = damageDetails;
        rental.rentalStatus = Enums.RentalStatus.COMPLETED;
        rental.vehicle.status = Enums.VehicleStatus.AVAILABLE;
        return rentals.save(rental);
    }

    @Override public Rental find(Long id) {
        return rentals.findById(id).orElseThrow(() -> new RentalNotFoundException(id));
    }
    @Override public List<Rental> all() { return rentals.findAll(); }
    @Override public List<Rental> forCustomer(AppUser customer) { return rentals.findByCustomerOrderByCreatedAtDesc(customer); }

    private int validateAndDays(Vehicle vehicle, LocalDate pickup, LocalDate ret) {
        if (vehicle.status == Enums.VehicleStatus.MAINTENANCE || vehicle.status == Enums.VehicleStatus.INACTIVE) {
            throw new VehicleNotAvailableException("Vehicle is not available for booking.");
        }
        if (pickup == null || ret == null || !pickup.isBefore(ret)) throw new InvalidBookingException("Return date must be after pickup date.");
        if (pickup.isBefore(LocalDate.now())) throw new InvalidBookingException("Pickup date cannot be in the past.");
        return (int) ChronoUnit.DAYS.between(pickup, ret);
    }
}
