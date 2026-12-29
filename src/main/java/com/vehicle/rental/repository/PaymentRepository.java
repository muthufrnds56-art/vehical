package com.vehicle.rental.repository;

import com.vehicle.rental.entity.AppUser;
import com.vehicle.rental.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByRentalRentalId(Long rentalId);
    @Query("select p from Payment p where p.rental.customer = :customer order by p.paymentDate desc")
    List<Payment> findByCustomer(@Param("customer") AppUser customer);
}
