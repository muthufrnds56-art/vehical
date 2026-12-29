package com.vehicle.rental.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "rentals")
public class Rental {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long rentalId;
    @ManyToOne(optional = false) public AppUser customer;
    @ManyToOne(optional = false) public Vehicle vehicle;
    public LocalDate pickupDate;
    public LocalDate returnDate;
    public LocalDate actualReturnDate;
    public String pickupLocation;
    public String returnLocation;
    public int numberOfDays;
    public BigDecimal baseAmount = BigDecimal.ZERO;
    public BigDecimal discount = BigDecimal.ZERO;
    public BigDecimal tax = BigDecimal.ZERO;
    public BigDecimal securityDeposit = BigDecimal.ZERO;
    public BigDecimal additionalCharges = BigDecimal.ZERO;
    public BigDecimal lateFee = BigDecimal.ZERO;
    public BigDecimal totalAmount = BigDecimal.ZERO;
    @Enumerated(EnumType.STRING) public Enums.PaymentStatus paymentStatus = Enums.PaymentStatus.PENDING;
    @Enumerated(EnumType.STRING) public Enums.RentalStatus rentalStatus = Enums.RentalStatus.PENDING;
    public String pickupCondition;
    public String returnCondition;
    public String damageDetails;
    public String fuelLevel;
    public LocalDateTime createdAt = LocalDateTime.now();
    public LocalDateTime updatedAt = LocalDateTime.now();
}
