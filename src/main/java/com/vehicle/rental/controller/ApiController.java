package com.vehicle.rental.controller;

import com.vehicle.rental.entity.Enums;
import com.vehicle.rental.entity.Payment;
import com.vehicle.rental.entity.Rental;
import com.vehicle.rental.entity.Vehicle;
import com.vehicle.rental.service.PaymentService;
import com.vehicle.rental.service.RentalService;
import com.vehicle.rental.service.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final VehicleService vehicleService;
    private final RentalService rentalService;
    private final PaymentService paymentService;

    public ApiController(VehicleService vehicleService, RentalService rentalService, PaymentService paymentService) {
        this.vehicleService = vehicleService;
        this.rentalService = rentalService;
        this.paymentService = paymentService;
    }

    @GetMapping("/vehicles")
    public List<Vehicle> getVehicles(@RequestParam(required = false) String q,
                                     @RequestParam(required = false) Enums.VehicleType type,
                                     @RequestParam(required = false) Enums.FuelType fuel,
                                     @RequestParam(required = false) Enums.Transmission transmission,
                                     @RequestParam(required = false) Enums.VehicleStatus status,
                                     @RequestParam(required = false) String location,
                                     @RequestParam(required = false) BigDecimal minPrice,
                                     @RequestParam(required = false) BigDecimal maxPrice) {
        return vehicleService.search(q, type, fuel, transmission, status, location, minPrice, maxPrice);
    }

    @GetMapping("/vehicles/{id}")
    public ResponseEntity<Vehicle> getVehicle(@PathVariable Long id) {
        return ResponseEntity.ok(vehicleService.find(id));
    }

    @PostMapping("/vehicles")
    public ResponseEntity<Vehicle> addVehicle(@RequestBody Vehicle vehicle) {
        return ResponseEntity.ok(vehicleService.save(vehicle));
    }

    @PutMapping("/vehicles/{id}")
    public ResponseEntity<Vehicle> updateVehicle(@PathVariable Long id, @RequestBody Vehicle vehicle) {
        vehicle.vehicleId = id;
        return ResponseEntity.ok(vehicleService.save(vehicle));
    }

    @DeleteMapping("/vehicles/{id}")
    public ResponseEntity<Map<String, String>> deleteVehicle(@PathVariable Long id) {
        vehicleService.markInactive(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Vehicle marked inactive");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/rentals")
    public List<Rental> getRentals() {
        return rentalService.all();
    }

    @GetMapping("/rentals/{id}")
    public ResponseEntity<Rental> getRental(@PathVariable Long id) {
        return ResponseEntity.ok(rentalService.find(id));
    }

    @GetMapping("/payments")
    public List<Payment> getPayments() {
        return paymentService.all();
    }
}
