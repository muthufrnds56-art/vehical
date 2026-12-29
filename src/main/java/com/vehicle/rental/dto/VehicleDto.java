package com.vehicle.rental.dto;

import com.vehicle.rental.entity.Enums;
import javax.validation.constraints.*;
import java.math.BigDecimal;

public class VehicleDto {

    private Long vehicleId;

    @NotBlank(message = "Vehicle number cannot be empty")
    private String vehicleNumber;

    @NotBlank(message = "Vehicle name cannot be empty")
    private String vehicleName;

    @NotBlank(message = "Brand cannot be empty")
    private String brand;

    @NotBlank(message = "Model cannot be empty")
    private String model;

    @NotNull(message = "Vehicle type is required")
    private Enums.VehicleType vehicleType;

    @NotNull(message = "Fuel type is required")
    private Enums.FuelType fuelType;

    @NotNull(message = "Transmission is required")
    private Enums.Transmission transmission;

    @Min(value = 1, message = "Seating capacity must be at least 1")
    private int seatingCapacity;

    @NotNull(message = "Rent per day is required")
    @Positive(message = "Rent per day must be positive")
    private BigDecimal rentPerDay;

    @PositiveOrZero(message = "Security deposit cannot be negative")
    private BigDecimal securityDeposit;

    @NotBlank(message = "Location cannot be empty")
    private String location;

    private String description;
    private String imageUrl;
    private Enums.VehicleStatus status = Enums.VehicleStatus.AVAILABLE;

    public Long getVehicleId() { return vehicleId; }
    public void setVehicleId(Long vehicleId) { this.vehicleId = vehicleId; }
    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }
    public String getVehicleName() { return vehicleName; }
    public void setVehicleName(String vehicleName) { this.vehicleName = vehicleName; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public Enums.VehicleType getVehicleType() { return vehicleType; }
    public void setVehicleType(Enums.VehicleType vehicleType) { this.vehicleType = vehicleType; }
    public Enums.FuelType getFuelType() { return fuelType; }
    public void setFuelType(Enums.FuelType fuelType) { this.fuelType = fuelType; }
    public Enums.Transmission getTransmission() { return transmission; }
    public void setTransmission(Enums.Transmission transmission) { this.transmission = transmission; }
    public int getSeatingCapacity() { return seatingCapacity; }
    public void setSeatingCapacity(int seatingCapacity) { this.seatingCapacity = seatingCapacity; }
    public BigDecimal getRentPerDay() { return rentPerDay; }
    public void setRentPerDay(BigDecimal rentPerDay) { this.rentPerDay = rentPerDay; }
    public BigDecimal getSecurityDeposit() { return securityDeposit; }
    public void setSecurityDeposit(BigDecimal securityDeposit) { this.securityDeposit = securityDeposit; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public Enums.VehicleStatus getStatus() { return status; }
    public void setStatus(Enums.VehicleStatus status) { this.status = status; }
}
