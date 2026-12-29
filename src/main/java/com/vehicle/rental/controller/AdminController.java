package com.vehicle.rental.controller;

import com.vehicle.rental.dto.VehicleDto;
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

import java.math.BigDecimal;
import java.security.Principal;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final VehicleService vehicleService;
    private final UserService userService;
    private final RentalService rentalService;
    private final PaymentService paymentService;

    public AdminController(VehicleService vehicleService, UserService userService,
                           RentalService rentalService, PaymentService paymentService) {
        this.vehicleService = vehicleService;
        this.userService = userService;
        this.rentalService = rentalService;
        this.paymentService = paymentService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalVehicles", vehicleService.search(null, null, null, null, null, null, null, null).size());
        model.addAttribute("availableVehicles", vehicleService.search(null, null, null, null, Enums.VehicleStatus.AVAILABLE, null, null, null).size());
        model.addAttribute("rentedVehicles", vehicleService.search(null, null, null, null, Enums.VehicleStatus.RENTED, null, null, null).size());
        model.addAttribute("maintenanceVehicles", vehicleService.search(null, null, null, null, Enums.VehicleStatus.MAINTENANCE, null, null, null).size());
        model.addAttribute("totalCustomers", userService.customers().size());
        model.addAttribute("activeRentals", rentalService.all().stream().filter(r -> r.rentalStatus == Enums.RentalStatus.ACTIVE).count());
        model.addAttribute("completedRentals", rentalService.all().stream().filter(r -> r.rentalStatus == Enums.RentalStatus.COMPLETED).count());
        model.addAttribute("totalRevenue", rentalService.all().stream().filter(r -> r.paymentStatus == Enums.PaymentStatus.SUCCESS).map(r -> r.totalAmount).reduce(BigDecimal.ZERO, BigDecimal::add));
        model.addAttribute("recentRentals", rentalService.all().stream().limit(10).collect(Collectors.toList()));
        return "admin/dashboard";
    }

    @GetMapping("/vehicles")
    public String vehicles(@RequestParam(required = false) String q,
                           @RequestParam(required = false) Enums.VehicleType type,
                           @RequestParam(required = false) Enums.VehicleStatus status,
                           Model model) {
        model.addAttribute("vehicles", vehicleService.search(q, type, null, null, status, null, null, null));
        model.addAttribute("q", q);
        model.addAttribute("type", type);
        model.addAttribute("status", status);
        return "admin/vehicles";
    }

    @GetMapping("/vehicles/add")
    public String addVehicleForm(Model model) {
        model.addAttribute("vehicleDto", new VehicleDto());
        model.addAttribute("vehicleTypes", Enums.VehicleType.values());
        model.addAttribute("fuelTypes", Enums.FuelType.values());
        model.addAttribute("transmissions", Enums.Transmission.values());
        model.addAttribute("statuses", Enums.VehicleStatus.values());
        return "admin/vehicle-form";
    }

    @PostMapping("/vehicles/add")
    public String addVehicle(@Valid @ModelAttribute("vehicleDto") VehicleDto dto,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("vehicleTypes", Enums.VehicleType.values());
            model.addAttribute("fuelTypes", Enums.FuelType.values());
            model.addAttribute("transmissions", Enums.Transmission.values());
            model.addAttribute("statuses", Enums.VehicleStatus.values());
            return "admin/vehicle-form";
        }
        Vehicle vehicle = new Vehicle();
        copyDtoToVehicle(dto, vehicle);
        vehicleService.save(vehicle);
        redirectAttributes.addFlashAttribute("success", "Vehicle added successfully.");
        return "redirect:/admin/vehicles";
    }

    @GetMapping("/vehicles/edit/{id}")
    public String editVehicleForm(@PathVariable Long id, Model model) {
        Vehicle vehicle = vehicleService.find(id);
        VehicleDto dto = new VehicleDto();
        dto.setVehicleId(vehicle.vehicleId);
        dto.setVehicleNumber(vehicle.vehicleNumber);
        dto.setVehicleName(vehicle.vehicleName);
        dto.setBrand(vehicle.brand);
        dto.setModel(vehicle.model);
        dto.setVehicleType(vehicle.vehicleType);
        dto.setFuelType(vehicle.fuelType);
        dto.setTransmission(vehicle.transmission);
        dto.setSeatingCapacity(vehicle.seatingCapacity);
        dto.setRentPerDay(vehicle.rentPerDay);
        dto.setSecurityDeposit(vehicle.securityDeposit);
        dto.setLocation(vehicle.location);
        dto.setDescription(vehicle.description);
        dto.setImageUrl(vehicle.imageUrl);
        dto.setStatus(vehicle.status);
        model.addAttribute("vehicleDto", dto);
        model.addAttribute("vehicleTypes", Enums.VehicleType.values());
        model.addAttribute("fuelTypes", Enums.FuelType.values());
        model.addAttribute("transmissions", Enums.Transmission.values());
        model.addAttribute("statuses", Enums.VehicleStatus.values());
        return "admin/vehicle-form";
    }

    @PostMapping("/vehicles/edit/{id}")
    public String editVehicle(@PathVariable Long id,
                              @Valid @ModelAttribute("vehicleDto") VehicleDto dto,
                              BindingResult result,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("vehicleTypes", Enums.VehicleType.values());
            model.addAttribute("fuelTypes", Enums.FuelType.values());
            model.addAttribute("transmissions", Enums.Transmission.values());
            model.addAttribute("statuses", Enums.VehicleStatus.values());
            return "admin/vehicle-form";
        }
        Vehicle vehicle = vehicleService.find(id);
        copyDtoToVehicle(dto, vehicle);
        vehicleService.save(vehicle);
        redirectAttributes.addFlashAttribute("success", "Vehicle updated successfully.");
        return "redirect:/admin/vehicles";
    }

    @PostMapping("/vehicles/delete/{id}")
    public String deleteVehicle(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        vehicleService.markInactive(id);
        redirectAttributes.addFlashAttribute("success", "Vehicle marked as inactive.");
        return "redirect:/admin/vehicles";
    }

    @PostMapping("/vehicles/status/{id}")
    public String updateStatus(@PathVariable Long id, @RequestParam Enums.VehicleStatus status, RedirectAttributes redirectAttributes) {
        vehicleService.updateStatus(id, status);
        redirectAttributes.addFlashAttribute("success", "Vehicle status updated.");
        return "redirect:/admin/vehicles";
    }

    @GetMapping("/customers")
    public String customers(Model model) {
        model.addAttribute("customers", userService.customers());
        return "admin/customers";
    }

    @GetMapping("/rentals")
    public String rentals(Model model) {
        model.addAttribute("rentals", rentalService.all());
        return "admin/rentals";
    }

    @PostMapping("/rentals/approve/{id}")
    public String approveRental(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        rentalService.approve(id);
        redirectAttributes.addFlashAttribute("success", "Rental approved.");
        return "redirect:/admin/rentals";
    }

    @PostMapping("/rentals/reject/{id}")
    public String rejectRental(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        rentalService.reject(id);
        redirectAttributes.addFlashAttribute("success", "Rental rejected.");
        return "redirect:/admin/rentals";
    }

    @GetMapping("/payments")
    public String payments(Model model) {
        model.addAttribute("payments", paymentService.all());
        return "admin/payments";
    }

    @GetMapping("/reports")
    public String reports(Model model) {
        model.addAttribute("totalVehicles", vehicleService.search(null, null, null, null, null, null, null, null).size());
        model.addAttribute("availableVehicles", vehicleService.search(null, null, null, null, Enums.VehicleStatus.AVAILABLE, null, null, null).size());
        model.addAttribute("rentedVehicles", vehicleService.search(null, null, null, null, Enums.VehicleStatus.RENTED, null, null, null).size());
        model.addAttribute("maintenanceVehicles", vehicleService.search(null, null, null, null, Enums.VehicleStatus.MAINTENANCE, null, null, null).size());
        model.addAttribute("totalCustomers", userService.customers().size());
        model.addAttribute("totalRentals", rentalService.all().size());
        model.addAttribute("activeRentals", rentalService.all().stream().filter(r -> r.rentalStatus == Enums.RentalStatus.ACTIVE).count());
        model.addAttribute("completedRentals", rentalService.all().stream().filter(r -> r.rentalStatus == Enums.RentalStatus.COMPLETED).count());
        model.addAttribute("cancelledRentals", rentalService.all().stream().filter(r -> r.rentalStatus == Enums.RentalStatus.CANCELLED).count());
        model.addAttribute("totalRevenue", rentalService.all().stream().filter(r -> r.paymentStatus == Enums.PaymentStatus.SUCCESS).map(r -> r.totalAmount).reduce(BigDecimal.ZERO, BigDecimal::add));
        return "admin/reports";
    }

    private void copyDtoToVehicle(VehicleDto dto, Vehicle vehicle) {
        vehicle.vehicleNumber = dto.getVehicleNumber();
        vehicle.vehicleName = dto.getVehicleName();
        vehicle.brand = dto.getBrand();
        vehicle.model = dto.getModel();
        vehicle.vehicleType = dto.getVehicleType();
        vehicle.fuelType = dto.getFuelType();
        vehicle.transmission = dto.getTransmission();
        vehicle.seatingCapacity = dto.getSeatingCapacity();
        vehicle.rentPerDay = dto.getRentPerDay();
        vehicle.securityDeposit = dto.getSecurityDeposit();
        vehicle.location = dto.getLocation();
        vehicle.description = dto.getDescription();
        vehicle.imageUrl = dto.getImageUrl();
        vehicle.status = dto.getStatus();
    }
}
