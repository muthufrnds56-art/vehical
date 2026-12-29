package com.vehicle.rental.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long notificationId;
    @ManyToOne public AppUser user;
    public String message;
    public boolean readFlag;
    public LocalDateTime createdAt = LocalDateTime.now();
}
