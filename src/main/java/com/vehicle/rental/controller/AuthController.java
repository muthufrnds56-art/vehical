package com.vehicle.rental.controller;

import com.vehicle.rental.dto.RegistrationDto;
import com.vehicle.rental.entity.AppUser;
import com.vehicle.rental.service.UserService;
import javax.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("registrationDto", new RegistrationDto());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("registrationDto") RegistrationDto dto,
                           BindingResult result,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "register";
        }
        try {
            userService.registerCustomer(dto.getFullName(), dto.getEmail(), dto.getPhone(),
                    dto.getPassword(), dto.getConfirmPassword(), dto.getAddress());
            redirectAttributes.addFlashAttribute("success", "Registration successful! Please login.");
            return "redirect:/login";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }

    @GetMapping("/default")
    public String defaultAfterLogin(Principal principal) {
        if (principal == null) {
            return "redirect:/login";
        }
        AppUser user = userService.currentUser(principal.getName());
        if (user.roles.contains(com.vehicle.rental.entity.Enums.RoleName.ADMIN)) {
            return "redirect:/admin/dashboard";
        } else if (user.roles.contains(com.vehicle.rental.entity.Enums.RoleName.STAFF)) {
            return "redirect:/staff/dashboard";
        }
        return "redirect:/customer/dashboard";
    }
}
