package com.vehicle.rental.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "maintenance")
public class Maintenance {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long maintenanceId;
    @ManyToOne(optional = false) public Vehicle vehicle;
    public String maintenanceType;
    @Column(length = 1000) public String description;
    public BigDecimal cost = BigDecimal.ZERO;
    public LocalDate startDate;
    public LocalDate endDate;
    @Enumerated(EnumType.STRING) public Enums.MaintenanceStatus status = Enums.MaintenanceStatus.OPEN;
}
