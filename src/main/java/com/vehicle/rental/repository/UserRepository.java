package com.vehicle.rental.repository;

import com.vehicle.rental.entity.AppUser;
import com.vehicle.rental.entity.Enums;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByEmail(String email);
    boolean existsByEmail(String email);
    List<AppUser> findByRolesContaining(Enums.RoleName roleName);
}
