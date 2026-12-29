package com.vehicle.rental.controller;

import com.vehicle.rental.entity.Enums;
import com.vehicle.rental.entity.Vehicle;
import com.vehicle.rental.service.VehicleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;

@Controller
public class HomeController {

    private final VehicleService vehicleService;

    public HomeController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping("/")
    public String home(Model model, Principal principal) {
        model.addAttribute("vehicles", vehicleService.search(null, null, null, null, Enums.VehicleStatus.AVAILABLE, null, null, null));
        if (principal != null) {
            model.addAttribute("username", principal.getName());
        }
        return "index";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }

    @GetMapping("/vehicles")
    public String vehicles(@RequestParam(required = false) String q,
                           @RequestParam(required = false) Enums.VehicleType type,
                           @RequestParam(required = false) Enums.FuelType fuel,
                           @RequestParam(required = false) Enums.Transmission transmission,
                           @RequestParam(required = false) Enums.VehicleStatus status,
                           @RequestParam(required = false) String location,
                           @RequestParam(required = false) java.math.BigDecimal minPrice,
                           @RequestParam(required = false) java.math.BigDecimal maxPrice,
                           Model model) {
        model.addAttribute("vehicles", vehicleService.search(q, type, fuel, transmission, status, location, minPrice, maxPrice));
        model.addAttribute("q", q);
        model.addAttribute("type", type);
        model.addAttribute("fuel", fuel);
        model.addAttribute("transmission", transmission);
        model.addAttribute("status", status);
        model.addAttribute("location", location);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);
        return "vehicles";
    }

    @GetMapping("/vehicles/{id}")
    public String vehicleDetails(@PathVariable Long id, Model model) {
        model.addAttribute("vehicle", vehicleService.find(id));
        return "vehicle-details";
    }
}
