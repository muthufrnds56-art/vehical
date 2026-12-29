package com.vehicle.rental.entity;

import javax.persistence.*;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import java.time.LocalDateTime;

@Entity
@Table(name = "reviews")
public class Review {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long reviewId;
    @ManyToOne(optional = false) public AppUser customer;
    @ManyToOne(optional = false) public Vehicle vehicle;
    @Min(1) @Max(5) public int rating;
    @Column(length = 800) public String comment;
    public LocalDateTime createdAt = LocalDateTime.now();
}
