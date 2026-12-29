package com.vehicle.rental.controller;

import com.vehicle.rental.entity.AppUser;
import com.vehicle.rental.entity.Enums;
import com.vehicle.rental.entity.Rental;
import com.vehicle.rental.service.RentalService;
import com.vehicle.rental.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.security.Principal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/staff")
public class StaffController {

    private final RentalService rentalService;
    private final UserService userService;

    public StaffController(RentalService rentalService, UserService userService) {
        this.rentalService = rentalService;
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<Rental> all = rentalService.all();
        model.addAttribute("totalBookings", all.size());
        model.addAttribute("pendingPickups", all.stream().filter(r -> r.rentalStatus == Enums.RentalStatus.CONFIRMED).count());
        model.addAttribute("activeRentals", all.stream().filter(r -> r.rentalStatus == Enums.RentalStatus.ACTIVE).count());
        model.addAttribute("recentRentals", all.stream().limit(10).collect(Collectors.toList()));
        return "staff/dashboard";
    }

    @GetMapping("/pickups")
    public String pickups(Model model) {
        model.addAttribute("rentals", rentalService.all().stream()
                .filter(r -> r.rentalStatus == Enums.RentalStatus.CONFIRMED)
                .collect(Collectors.toList()));
        return "staff/pickups";
    }

    @PostMapping("/pickups/{rentalId}")
    public String verifyPickup(@PathVariable Long rentalId,
                               @RequestParam String condition,
                               Principal principal,
                               RedirectAttributes redirectAttributes) {
        AppUser staff = userService.currentUser(principal.getName());
        rentalService.pickup(rentalId, condition, staff);
        redirectAttributes.addFlashAttribute("success", "Pickup verified. Rental is now active.");
        return "redirect:/staff/pickups";
    }

    @GetMapping("/returns")
    public String returns(Model model) {
        model.addAttribute("rentals", rentalService.all().stream()
                .filter(r -> r.rentalStatus == Enums.RentalStatus.ACTIVE)
                .collect(Collectors.toList()));
        return "staff/returns";
    }

    @GetMapping("/returns/{rentalId}")
    public String returnForm(@PathVariable Long rentalId, Model model) {
        model.addAttribute("rental", rentalService.find(rentalId));
        return "staff/return-form";
    }

    @PostMapping("/returns/{rentalId}")
    public String processReturn(@PathVariable Long rentalId,
                                @RequestParam LocalDate actualReturnDate,
                                @RequestParam String condition,
                                @RequestParam String fuelLevel,
                                @RequestParam(required = false) String damageDetails,
                                @RequestParam(required = false) BigDecimal additionalCharges,
                                RedirectAttributes redirectAttributes) {
        rentalService.returnVehicle(rentalId, actualReturnDate, condition, fuelLevel, damageDetails, additionalCharges);
        redirectAttributes.addFlashAttribute("success", "Vehicle return processed successfully.");
        return "redirect:/staff/returns";
    }

    @GetMapping("/maintenance")
    public String maintenance(Model model) {
        model.addAttribute("rentals", rentalService.all().stream()
                .filter(r -> r.rentalStatus == Enums.RentalStatus.ACTIVE || r.rentalStatus == Enums.RentalStatus.COMPLETED)
                .collect(Collectors.toList()));
        return "staff/maintenance";
    }
}
