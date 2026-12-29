package com.vehicle.rental.repository;

import com.vehicle.rental.entity.AppUser;
import com.vehicle.rental.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findTop5ByUserOrderByCreatedAtDesc(AppUser user);
}
