package com.vehicle.rental.repository;

import com.vehicle.rental.entity.AppUser;
import com.vehicle.rental.entity.Enums;
import com.vehicle.rental.entity.Rental;
import com.vehicle.rental.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface RentalRepository extends JpaRepository<Rental, Long> {
    List<Rental> findByCustomerOrderByCreatedAtDesc(AppUser customer);
    List<Rental> findTop5ByOrderByCreatedAtDesc();
    long countByRentalStatus(Enums.RentalStatus status);
    long countByCustomer(AppUser customer);
    long countByCustomerAndRentalStatus(AppUser customer, Enums.RentalStatus status);

    @Query("select count(r) > 0 from Rental r "
            + "where r.vehicle = :vehicle "
            + "and r.rentalStatus in (com.vehicle.rental.entity.Enums$RentalStatus.PENDING, "
            + "                       com.vehicle.rental.entity.Enums$RentalStatus.CONFIRMED, "
            + "                       com.vehicle.rental.entity.Enums$RentalStatus.ACTIVE) "
            + "and :pickup < r.returnDate "
            + "and :ret > r.pickupDate")
    boolean existsOverlapping(@Param("vehicle") Vehicle vehicle,
                              @Param("pickup") LocalDate pickup,
                              @Param("ret") LocalDate ret);

    @Query("select coalesce(sum(r.totalAmount), 0) from Rental r where r.paymentStatus = com.vehicle.rental.entity.Enums$PaymentStatus.SUCCESS")
    java.math.BigDecimal totalRevenue();
}
