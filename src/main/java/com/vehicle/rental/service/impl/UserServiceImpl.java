package com.vehicle.rental.service.impl;

import com.vehicle.rental.entity.AppUser;
import com.vehicle.rental.entity.Enums;
import com.vehicle.rental.repository.UserRepository;
import com.vehicle.rental.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository users;
    private final PasswordEncoder encoder;

    public UserServiceImpl(UserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }

    @Override
    @Transactional
    public AppUser registerCustomer(String fullName, String email, String phone, String password, String confirmPassword, String address) {
        if (fullName == null || fullName.trim().isEmpty()) throw new IllegalArgumentException("Name cannot be empty.");
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) throw new IllegalArgumentException("Enter a valid email.");
        if (phone == null || !phone.matches("^[0-9]{10}$")) throw new IllegalArgumentException("Phone number must be 10 digits.");
        if (password == null || password.length() < 8) throw new IllegalArgumentException("Password must contain at least 8 characters.");
        if (!password.equals(confirmPassword)) throw new IllegalArgumentException("Password and confirm password must match.");
        if (users.existsByEmail(email)) throw new IllegalArgumentException("Email is already registered.");
        AppUser user = new AppUser();
        user.fullName = fullName;
        user.email = email.toLowerCase();
        user.phone = phone;
        user.address = address;
        user.password = encoder.encode(password);
        user.roles.add(Enums.RoleName.CUSTOMER);
        return users.save(user);
    }

    @Override
    public AppUser currentUser(String email) {
        return users.findByEmail(email).orElseThrow(() -> new IllegalArgumentException("User not found."));
    }

    @Override
    public List<AppUser> customers() {
        return users.findByRolesContaining(Enums.RoleName.CUSTOMER);
    }
}
