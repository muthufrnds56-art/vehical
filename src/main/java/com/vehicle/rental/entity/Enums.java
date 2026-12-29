package com.vehicle.rental.entity;

public final class Enums {
    private Enums() {}
    public enum RoleName { ADMIN, CUSTOMER, STAFF }
    public enum VehicleType { CAR, SUV, SEDAN, BIKE, SCOOTER, VAN, LUXURY }
    public enum FuelType { PETROL, DIESEL, ELECTRIC, CNG }
    public enum Transmission { MANUAL, AUTOMATIC }
    public enum VehicleStatus { AVAILABLE, BOOKED, RENTED, MAINTENANCE, INACTIVE }
    public enum RentalStatus { PENDING, CONFIRMED, ACTIVE, COMPLETED, CANCELLED, REJECTED }
    public enum PaymentStatus { PENDING, SUCCESS, FAILED, REFUNDED }
    public enum PaymentMethod { UPI, CREDIT_CARD, DEBIT_CARD, CASH }
    public enum MaintenanceStatus { OPEN, IN_PROGRESS, COMPLETED }
}
