package com.vehicle.rental.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class Payment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long paymentId;
    @OneToOne(optional = false) public Rental rental;
    public BigDecimal amount;
    @Enumerated(EnumType.STRING) public Enums.PaymentMethod paymentMethod;
    @Column(unique = true) public String transactionId;
    public LocalDateTime paymentDate = LocalDateTime.now();
    @Enumerated(EnumType.STRING) public Enums.PaymentStatus paymentStatus = Enums.PaymentStatus.PENDING;
}
