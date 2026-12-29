package com.vehicle.rental.service;

import com.vehicle.rental.entity.AppUser;
import com.vehicle.rental.entity.Enums;
import java.util.List;

public interface UserService {
    AppUser registerCustomer(String fullName, String email, String phone, String password, String confirmPassword, String address);
    AppUser currentUser(String email);
    List<AppUser> customers();
}
