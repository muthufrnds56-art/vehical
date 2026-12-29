package com.vehicle.rental.repository;

import com.vehicle.rental.entity.Enums;
import com.vehicle.rental.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    @Query("select v from Vehicle v where "
            + "(:q is null or lower(v.vehicleName) like lower(concat('%', :q, '%')) or lower(v.brand) like lower(concat('%', :q, '%'))) and "
            + "(:type is null or v.vehicleType = :type) and "
            + "(:fuel is null or v.fuelType = :fuel) and "
            + "(:transmission is null or v.transmission = :transmission) and "
            + "(:status is null or v.status = :status) and "
            + "(:location is null or lower(v.location) like lower(concat('%', :location, '%'))) and "
            + "(:minPrice is null or v.rentPerDay >= :minPrice) and "
            + "(:maxPrice is null or v.rentPerDay <= :maxPrice) "
            + "order by v.updatedAt desc")
    List<Vehicle> search(@Param("q") String q,
                         @Param("type") Enums.VehicleType type,
                         @Param("fuel") Enums.FuelType fuel,
                         @Param("transmission") Enums.Transmission transmission,
                         @Param("status") Enums.VehicleStatus status,
                         @Param("location") String location,
                         @Param("minPrice") BigDecimal minPrice,
                         @Param("maxPrice") BigDecimal maxPrice);

    long countByStatus(Enums.VehicleStatus status);
    long countByVehicleType(Enums.VehicleType type);
}
