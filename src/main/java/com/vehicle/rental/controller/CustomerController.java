package com.vehicle.rental.controller;

import com.vehicle.rental.dto.BookingDto;
import com.vehicle.rental.entity.AppUser;
import com.vehicle.rental.entity.Enums;
import com.vehicle.rental.entity.Payment;
import com.vehicle.rental.entity.Rental;
import com.vehicle.rental.entity.Vehicle;
import com.vehicle.rental.service.PaymentService;
import com.vehicle.rental.service.RentalService;
import com.vehicle.rental.service.UserService;
import com.vehicle.rental.service.VehicleService;
import javax.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    private final UserService userService;
    private final VehicleService vehicleService;
    private final RentalService rentalService;
    private final PaymentService paymentService;

    public CustomerController(UserService userService, VehicleService vehicleService,
                              RentalService rentalService, PaymentService paymentService) {
        this.userService = userService;
        this.vehicleService = vehicleService;
        this.rentalService = rentalService;
        this.paymentService = paymentService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Principal principal, Model model) {
        AppUser user = userService.currentUser(principal.getName());
        List<Rental> rentals = rentalService.forCustomer(user);
        model.addAttribute("totalBookings", rentals.size());
        model.addAttribute("activeRental", rentals.stream().filter(r -> r.rentalStatus == Enums.RentalStatus.ACTIVE).count());
        model.addAttribute("completedRentals", rentals.stream().filter(r -> r.rentalStatus == Enums.RentalStatus.COMPLETED).count());
        model.addAttribute("totalSpent", rentals.stream().filter(r -> r.paymentStatus == Enums.PaymentStatus.SUCCESS).map(r -> r.totalAmount).reduce(java.math.BigDecimal.ZERO, java.math.BigDecimal::add));
        model.addAttribute("recentBookings", rentals.stream().limit(5).collect(Collectors.toList()));
        model.addAttribute("user", user);
        return "customer/dashboard";
    }

    @GetMapping("/profile")
    public String profile(Principal principal, Model model) {
        model.addAttribute("user", userService.currentUser(principal.getName()));
        return "customer/profile";
    }

    @GetMapping("/vehicles")
    public String vehicles(@RequestParam(required = false) String q,
                           @RequestParam(required = false) Enums.VehicleType type,
                           @RequestParam(required = false) Enums.FuelType fuel,
                           @RequestParam(required = false) Enums.Transmission transmission,
                           @RequestParam(required = false) String location,
                           @RequestParam(required = false) java.math.BigDecimal minPrice,
                           @RequestParam(required = false) java.math.BigDecimal maxPrice,
                           Model model) {
        model.addAttribute("vehicles", vehicleService.search(q, type, fuel, transmission, Enums.VehicleStatus.AVAILABLE, location, minPrice, maxPrice));
        return "customer/vehicles";
    }

    @GetMapping("/book/{vehicleId}")
    public String bookingForm(@PathVariable Long vehicleId, Model model) {
        model.addAttribute("vehicle", vehicleService.find(vehicleId));
        model.addAttribute("bookingDto", new BookingDto());
        return "customer/booking";
    }

    @PostMapping("/book")
    public String book(@Valid @ModelAttribute("bookingDto") BookingDto dto,
                       BindingResult result,
                       Principal principal,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("vehicle", vehicleService.find(dto.getVehicleId()));
            return "customer/booking";
        }
        AppUser user = userService.currentUser(principal.getName());
        try {
            Rental rental = rentalService.book(user, dto.getVehicleId(), dto.getPickupDate(),
                    dto.getReturnDate(), dto.getPickupLocation(), dto.getReturnLocation());
            redirectAttributes.addFlashAttribute("success", "Booking created successfully. Please complete payment.");
            return "redirect:/customer/pay/" + rental.rentalId;
        } catch (Exception e) {
            model.addAttribute("vehicle", vehicleService.find(dto.getVehicleId()));
            model.addAttribute("error", e.getMessage());
            return "customer/booking";
        }
    }

    @GetMapping("/pay/{rentalId}")
    public String payForm(@PathVariable Long rentalId, Model model) {
        model.addAttribute("rental", rentalService.find(rentalId));
        model.addAttribute("methods", Enums.PaymentMethod.values());
        return "customer/payment";
    }

    @PostMapping("/pay/{rentalId}")
    public String pay(@PathVariable Long rentalId,
                      @RequestParam Enums.PaymentMethod method,
                      RedirectAttributes redirectAttributes) {
        Payment payment = paymentService.pay(rentalId, method);
        redirectAttributes.addFlashAttribute("success", "Payment successful! Transaction ID: " + payment.transactionId);
        return "redirect:/customer/bookings";
    }

    @GetMapping("/bookings")
    public String bookings(Principal principal, Model model) {
        AppUser user = userService.currentUser(principal.getName());
        model.addAttribute("bookings", rentalService.forCustomer(user));
        return "customer/bookings";
    }

    @GetMapping("/rentals")
    public String rentals(Principal principal, Model model) {
        AppUser user = userService.currentUser(principal.getName());
        model.addAttribute("rentals", rentalService.forCustomer(user));
        return "customer/rentals";
    }

    @GetMapping("/payments")
    public String payments(Principal principal, Model model) {
        AppUser user = userService.currentUser(principal.getName());
        model.addAttribute("payments", paymentService.forCustomer(user));
        return "customer/payments";
    }

    @GetMapping("/invoice/{rentalId}")
    public String invoice(@PathVariable Long rentalId, Model model) {
        model.addAttribute("rental", rentalService.find(rentalId));
        return "customer/invoice";
    }

    @PostMapping("/cancel/{rentalId}")
    public String cancel(@PathVariable Long rentalId, Principal principal, RedirectAttributes redirectAttributes) {
        AppUser user = userService.currentUser(principal.getName());
        rentalService.cancel(rentalId, user);
        redirectAttributes.addFlashAttribute("success", "Booking cancelled successfully.");
        return "redirect:/customer/bookings";
    }
}
