package com.vehicle.rental.service;

import com.vehicle.rental.entity.Enums;
import com.vehicle.rental.entity.Payment;
import com.vehicle.rental.entity.AppUser;
import java.util.List;

public interface PaymentService {
    Payment pay(Long rentalId, Enums.PaymentMethod method);
    List<Payment> all();
    List<Payment> forCustomer(AppUser customer);
}
