# Vehicle Rental Management System

A full-stack **Spring Boot** vehicle rental management application with role-based access for **Customers**, **Staff**, and **Administrators**.

## Live Preview

- **Static Preview (GitHub Pages):** https://muthufrnds56-art.github.io/vehical/
- **Repository:** https://github.com/muthufrnds56-art/vehical

> Note: GitHub Pages hosts static HTML/CSS/JS only, so the live link serves an interactive static preview of the catalog, filters, vehicle details, and rent calculator. To run the full backend with authentication, booking, payments, admin reports, and database persistence, run the Spring Boot app locally using the instructions below.

## Tech Stack

- **Backend:** Java 8+, Spring Boot 2.7.18, Spring MVC, Spring Data JPA, Spring Security (BCrypt)
- **Frontend:** Thymeleaf, HTML5, CSS3, JavaScript, Bootstrap 5
- **Database:** MySQL 8 (default) or H2 in-memory (`dev` profile)
- **Build Tool:** Maven

## Run Locally

### Option 1: Quick Start with H2 In-Memory Database (`dev` profile)

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

Open http://localhost:8080 (H2 console available at http://localhost:8080/h2-console).

### Option 2: Run with MySQL

Ensure MySQL is running and configure environment variables if needed:

- `DB_URL` (default: `jdbc:mysql://localhost:3306/vehicle_rental_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`)
- `DB_USERNAME` (default: `root`)
- `DB_PASSWORD` (default: `root`)
- `PORT` (default: `8080`)

Then run:

```bash
mvn spring-boot:run
```

## Demo Accounts (Local Spring Boot App)

Seeded automatically on startup by `DataInitializer`:

| Role | Email | Password |
|------|-------|----------|
| Admin | `admin@vehiclerental.com` | `Admin@123` |
| Staff | `staff@vehiclerental.com` | `Staff@123` |
| Customer | `aarav@gmail.com` | `Customer@123` |

## Project Structure

```text
├── docs/                          # Static HTML/CSS/JS preview deployed to GitHub Pages
├── src/main/java/com/vehicle/rental/
│   ├── config/                    # Seed data initializer
│   ├── controller/                # MVC & API controllers
│   ├── dto/                       # Form/request DTOs
│   ├── entity/                    # JPA entities & enums
│   ├── exception/                 # Custom exceptions & global handler
│   ├── repository/                # Spring Data JPA repositories
│   ├── security/                  # Spring Security config
│   └── service/                   # Business logic services
├── src/main/resources/
│   ├── static/                    # CSS & JS assets
│   ├── templates/                 # Thymeleaf templates (public, customer, staff, admin)
│   ├── application.properties     # MySQL configuration
│   └── application-dev.properties # H2 development configuration
└── pom.xml                        # Maven project configuration
```
