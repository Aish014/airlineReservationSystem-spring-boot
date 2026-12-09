# Airline Reservation System

A web-based airline reservation system built with Spring Boot. It supports flight search, ticket booking, user accounts, booking management, coupons, and an admin dashboard for managing flights.

## Features

- User registration and login
- Search flights by source and destination
- Flight booking and ticket confirmation
- View and manage booked flights
- Profile update functionality
- Coupon support
- Admin login and dashboard
- Add, update, and manage flight details
- View passenger booking information

## Tech Stack

- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- JSP
- Maven
- Oracle Database

## Project Structure

```text
src/
├── main/
│   ├── java/com/demo/
│   │   ├── controller/     # Request controllers
│   │   ├── model/          # Entity classes
│   │   ├── repository/     # Database repositories
│   │   ├── service/        # Business logic
│   │   └── validation/     # Form validation
│   ├── resources/
│   │   └── application.properties
│   └── webapp/views/       # JSP pages
└── test/
