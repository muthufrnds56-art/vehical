package com.vehicle.rental.config;

import com.vehicle.rental.entity.AppUser;
import com.vehicle.rental.entity.Enums;
import com.vehicle.rental.entity.Vehicle;
import com.vehicle.rental.repository.UserRepository;
import com.vehicle.rental.repository.VehicleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(UserRepository users, VehicleRepository vehicles, PasswordEncoder encoder) {
        return args -> {
            if (!users.findByEmail("admin@vehiclerental.com").isPresent()) {
                AppUser admin = new AppUser();
                admin.fullName = "System Admin";
                admin.email = "admin@vehiclerental.com";
                admin.phone = "9876543210";
                admin.address = "Bangalore, Karnataka";
                admin.password = encoder.encode("Admin@123");
                admin.roles.add(Enums.RoleName.ADMIN);
                users.save(admin);
            }

            if (!users.findByEmail("staff@vehiclerental.com").isPresent()) {
                AppUser staff = new AppUser();
                staff.fullName = "Ravi Staff";
                staff.email = "staff@vehiclerental.com";
                staff.phone = "9876543211";
                staff.address = "Mumbai, Maharashtra";
                staff.password = encoder.encode("Staff@123");
                staff.roles.add(Enums.RoleName.STAFF);
                users.save(staff);
            }

            String[][] customers = {
                    {"Aarav Sharma", "aarav@gmail.com", "9876543221", "Customer@123", "Delhi"},
                    {"Priya Patel", "priya@gmail.com", "9876543222", "Customer@123", "Ahmedabad"},
                    {"Rohan Gupta", "rohan@gmail.com", "9876543223", "Customer@123", "Pune"},
                    {"Sneha Reddy", "sneha@gmail.com", "9876543224", "Customer@123", "Hyderabad"},
                    {"Vikram Singh", "vikram@gmail.com", "9876543225", "Customer@123", "Jaipur"}
            };
            for (String[] c : customers) {
                if (!users.findByEmail(c[1]).isPresent()) {
                    AppUser user = new AppUser();
                    user.fullName = c[0];
                    user.email = c[1];
                    user.phone = c[2];
                    user.address = c[4];
                    user.password = encoder.encode(c[3]);
                    user.roles.add(Enums.RoleName.CUSTOMER);
                    users.save(user);
                }
            }

            if (vehicles.count() == 0) {
                addVehicle(vehicles, "KA-01-AB-1234", "Swift", "Maruti", "VDI", Enums.VehicleType.CAR,
                        Enums.FuelType.DIESEL, Enums.Transmission.MANUAL, 5,
                        new BigDecimal("1500"), new BigDecimal("3000"), "Bangalore",
                        "Compact and fuel-efficient hatchback perfect for city drives.",
                        "https://images.unsplash.com/photo-1549317661-bd32c8ce0db2?auto=format&fit=crop&w=800&q=80");

                addVehicle(vehicles, "MH-02-CD-5678", "Creta", "Hyundai", "SX", Enums.VehicleType.SUV,
                        Enums.FuelType.PETROL, Enums.Transmission.AUTOMATIC, 5,
                        new BigDecimal("2800"), new BigDecimal("5000"), "Mumbai",
                        "Spacious SUV with premium comfort for family trips.",
                        "https://images.unsplash.com/photo-1605559424843-9e4c228bf1c2?auto=format&fit=crop&w=800&q=80");

                addVehicle(vehicles, "DL-03-EF-9012", "City", "Honda", "V CVT", Enums.VehicleType.SEDAN,
                        Enums.FuelType.PETROL, Enums.Transmission.AUTOMATIC, 5,
                        new BigDecimal("2200"), new BigDecimal("4000"), "Delhi",
                        "Elegant sedan with smooth ride and excellent mileage.",
                        "https://images.unsplash.com/photo-1619767886558-efdc259cde1a?auto=format&fit=crop&w=800&q=80");

                addVehicle(vehicles, "TN-04-GH-3456", "Royal Enfield", "Royal Enfield", "Classic 350", Enums.VehicleType.BIKE,
                        Enums.FuelType.PETROL, Enums.Transmission.MANUAL, 2,
                        new BigDecimal("1200"), new BigDecimal("2000"), "Chennai",
                        "Iconic cruiser bike for an unforgettable riding experience.",
                        "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?auto=format&fit=crop&w=800&q=80");

                addVehicle(vehicles, "TS-05-IJ-7890", "Activa 6G", "Honda", "Standard", Enums.VehicleType.SCOOTER,
                        Enums.FuelType.PETROL, Enums.Transmission.AUTOMATIC, 2,
                        new BigDecimal("600"), new BigDecimal("1000"), "Hyderabad",
                        "Reliable and easy-to-ride scooter for daily commute.",
                        "https://images.unsplash.com/photo-1571188654248-7a89213915f7?auto=format&fit=crop&w=800&q=80");

                addVehicle(vehicles, "GJ-06-KL-2345", "Innova Crysta", "Toyota", "GX", Enums.VehicleType.VAN,
                        Enums.FuelType.DIESEL, Enums.Transmission.MANUAL, 7,
                        new BigDecimal("3500"), new BigDecimal("6000"), "Ahmedabad",
                        "Premium MPV ideal for group travel and long journeys.",
                        "https://images.unsplash.com/photo-1612825173281-9a193378527e?auto=format&fit=crop&w=800&q=80");

                addVehicle(vehicles, "RJ-07-MN-6789", "BMW 5 Series", "BMW", "530i", Enums.VehicleType.LUXURY,
                        Enums.FuelType.PETROL, Enums.Transmission.AUTOMATIC, 5,
                        new BigDecimal("8000"), new BigDecimal("15000"), "Jaipur",
                        "Luxury sedan with top-tier performance and comfort.",
                        "https://images.unsplash.com/photo-1555215695-3004980ad54e?auto=format&fit=crop&w=800&q=80");

                addVehicle(vehicles, "KA-08-OP-0123", "Baleno", "Maruti", "Alpha", Enums.VehicleType.CAR,
                        Enums.FuelType.PETROL, Enums.Transmission.MANUAL, 5,
                        new BigDecimal("1400"), new BigDecimal("2500"), "Bangalore",
                        "Premium hatchback with stylish design and great features.",
                        "https://images.unsplash.com/photo-1617469767053-d3b523a0b982?auto=format&fit=crop&w=800&q=80");

                addVehicle(vehicles, "MH-09-QR-4568", "Nexon", "Tata", "XZ+", Enums.VehicleType.SUV,
                        Enums.FuelType.ELECTRIC, Enums.Transmission.AUTOMATIC, 5,
                        new BigDecimal("2500"), new BigDecimal("4500"), "Pune",
                        "Electric SUV with zero emissions and modern technology.",
                        "https://images.unsplash.com/photo-1560958089-b8a1929cea89?auto=format&fit=crop&w=800&q=80");

                addVehicle(vehicles, "DL-10-ST-8901", "Dzire", "Maruti", "VXI", Enums.VehicleType.SEDAN,
                        Enums.FuelType.CNG, Enums.Transmission.MANUAL, 5,
                        new BigDecimal("1300"), new BigDecimal("2500"), "Delhi",
                        "CNG sedan offering excellent fuel economy for budget travelers.",
                        "https://images.unsplash.com/photo-1603584173870-7f23fdae1b7a?auto=format&fit=crop&w=800&q=80");

                addVehicle(vehicles, "TN-11-UV-2346", "KTM Duke", "KTM", "200", Enums.VehicleType.BIKE,
                        Enums.FuelType.PETROL, Enums.Transmission.MANUAL, 2,
                        new BigDecimal("1000"), new BigDecimal("2000"), "Chennai",
                        "Sporty bike with aggressive styling and thrilling performance.",
                        "https://images.unsplash.com/photo-1568772585407-9361f9bf3a87?auto=format&fit=crop&w=800&q=80");

                addVehicle(vehicles, "TS-12-WX-6780", "TVS Jupiter", "TVS", "125", Enums.VehicleType.SCOOTER,
                        Enums.FuelType.PETROL, Enums.Transmission.AUTOMATIC, 2,
                        new BigDecimal("550"), new BigDecimal("1000"), "Hyderabad",
                        "Comfortable scooter with excellent mileage and storage space.",
                        "https://images.unsplash.com/photo-1616348436168-de43ad0db179?auto=format&fit=crop&w=800&q=80");

                addVehicle(vehicles, "GJ-13-YZ-0124", "Fortuner", "Toyota", "Legender", Enums.VehicleType.SUV,
                        Enums.FuelType.DIESEL, Enums.Transmission.AUTOMATIC, 7,
                        new BigDecimal("4500"), new BigDecimal("8000"), "Ahmedabad",
                        "Powerful SUV built for adventure and off-road capability.",
                        "https://images.unsplash.com/photo-1533473359331-0135ef1b58bf?auto=format&fit=crop&w=800&q=80");

                addVehicle(vehicles, "RJ-14-AB-4579", "Mercedes E-Class", "Mercedes", "E200", Enums.VehicleType.LUXURY,
                        Enums.FuelType.PETROL, Enums.Transmission.AUTOMATIC, 5,
                        new BigDecimal("10000"), new BigDecimal("20000"), "Jaipur",
                        "Premium luxury sedan with unmatched elegance and technology.",
                        "https://images.unsplash.com/photo-1618843479313-40f8afb4b4d8?auto=format&fit=crop&w=800&q=80");

                addVehicle(vehicles, "KA-15-CD-8902", "Ertiga", "Maruti", "ZXI", Enums.VehicleType.VAN,
                        Enums.FuelType.PETROL, Enums.Transmission.MANUAL, 7,
                        new BigDecimal("2500"), new BigDecimal("4000"), "Bangalore",
                        "Family MPV with comfortable seating and ample boot space.",
                        "https://images.unsplash.com/photo-1549399542-7e3f8b79c341?auto=format&fit=crop&w=800&q=80");
            }
        };
    }

    private void addVehicle(VehicleRepository vehicles, String number, String name, String brand, String model,
                             Enums.VehicleType type, Enums.FuelType fuel, Enums.Transmission transmission,
                             int seats, BigDecimal rent, BigDecimal deposit, String location,
                             String description, String imageUrl) {
        Vehicle v = new Vehicle();
        v.vehicleNumber = number;
        v.vehicleName = name;
        v.brand = brand;
        v.model = model;
        v.vehicleType = type;
        v.fuelType = fuel;
        v.transmission = transmission;
        v.seatingCapacity = seats;
        v.rentPerDay = rent;
        v.securityDeposit = deposit;
        v.location = location;
        v.description = description;
        v.imageUrl = imageUrl;
        v.status = Enums.VehicleStatus.AVAILABLE;
        vehicles.save(v);
    }
}
