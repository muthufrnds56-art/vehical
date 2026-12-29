package com.vehicle.rental.service.impl;

import com.vehicle.rental.entity.AppUser;
import com.vehicle.rental.entity.Enums;
import com.vehicle.rental.entity.Payment;
import com.vehicle.rental.entity.Rental;
import com.vehicle.rental.repository.PaymentRepository;
import com.vehicle.rental.repository.RentalRepository;
import com.vehicle.rental.service.PaymentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class PaymentServiceImpl implements PaymentService {
    private final PaymentRepository payments;
    private final RentalRepository rentals;

    public PaymentServiceImpl(PaymentRepository payments, RentalRepository rentals) {
        this.payments = payments;
        this.rentals = rentals;
    }

    @Override
    @Transactional
    public Payment pay(Long rentalId, Enums.PaymentMethod method) {
        Rental rental = rentals.findById(rentalId).orElseThrow(() -> new IllegalArgumentException("Rental not found."));
        Payment payment = payments.findByRentalRentalId(rentalId).orElseGet(Payment::new);
        payment.rental = rental;
        payment.amount = rental.totalAmount;
        payment.paymentMethod = method;
        payment.transactionId = "DEMO-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        payment.paymentStatus = Enums.PaymentStatus.SUCCESS;
        rental.paymentStatus = Enums.PaymentStatus.SUCCESS;
        rental.rentalStatus = Enums.RentalStatus.CONFIRMED;
        rental.vehicle.status = Enums.VehicleStatus.BOOKED;
        rentals.save(rental);
        return payments.save(payment);
    }

    @Override public List<Payment> all() { return payments.findAll(); }
    @Override public List<Payment> forCustomer(AppUser customer) { return payments.findByCustomer(customer); }
}
