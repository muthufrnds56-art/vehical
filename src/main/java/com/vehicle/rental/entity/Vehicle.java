package com.vehicle.rental.entity;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "vehicles", indexes = {
        @Index(name = "idx_vehicle_brand", columnList = "brand"),
        @Index(name = "idx_vehicle_type_status", columnList = "vehicleType,status")
})
public class Vehicle {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long vehicleId;
    @NotBlank @Column(unique = true) public String vehicleNumber;
    @NotBlank public String vehicleName;
    @NotBlank public String brand;
    @NotBlank public String model;
    @Enumerated(EnumType.STRING) public Enums.VehicleType vehicleType;
    @Enumerated(EnumType.STRING) public Enums.FuelType fuelType;
    @Enumerated(EnumType.STRING) public Enums.Transmission transmission;
    @Min(1) public int seatingCapacity;
    @Positive public BigDecimal rentPerDay;
    @PositiveOrZero public BigDecimal securityDeposit;
    @NotBlank public String location;
    @Column(length = 1200) public String description;
    public String imageUrl;
    @Enumerated(EnumType.STRING) public Enums.VehicleStatus status = Enums.VehicleStatus.AVAILABLE;
    public LocalDateTime createdAt = LocalDateTime.now();
    public LocalDateTime updatedAt = LocalDateTime.now();
}
