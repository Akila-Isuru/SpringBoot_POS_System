# Spring Boot POS (Point of Sale) System

---

## Project Overview

This is a comprehensive **Point of Sale (POS) system** developed as a full-stack application. The backend is powered by **Spring Boot**, providing a robust RESTful API, while the frontend is built with **HTML, CSS, and jQuery (AJAX)** for a dynamic and responsive user experience. This system demonstrates core CRUD (Create, Read, Update, Delete) operations for Customers and Items, alongside a robust Order Management module that includes real-time stock management.

---

## Features

* **Customer Management:**
    * Add, update, and delete customer details.
    * Client-side validation using Regular Expressions (RegEx) for data integrity.
    * Server-side validation using Spring Boot Bean Validation (`@NotBlank`, `@Pattern`, `@Size`).
* **Item Management:**
    * Add, update, and delete item details (Name, Price, Quantity).
    * Ensures positive values for item price and quantity using `@Positive` annotation.
    * Dynamic table updates for real-time inventory viewing.
* **Order Placement:**
    * Select customers and add multiple items to a temporary cart.
    * Calculates total order cost dynamically.
    * **Transactional Order Processing:** Ensures atomicity; if an order is placed, item stock is simultaneously decremented. If any part fails, the entire transaction rolls back, guaranteeing data consistency.
    * Server-side validation for order details.
* **RESTful API:**
    * Clear and well-defined API endpoints for all operations.
    * Utilizes HTTP methods (POST, GET, PUT, DELETE) appropriately.
* **Global Exception Handling:**
    * Centralized error handling for consistent API responses.
    * Manages validation errors gracefully, returning meaningful messages to the client.
* **Responsive Frontend:**
    * AJAX-driven UI provides a smooth, single-page application feel without full page reloads.

---

## Technologies Used

* **Backend:**
    * **Java 21+**
    * **Spring Boot**
    * **Spring Data JPA** (for database interaction)
    * **Maven** (for dependency management)
    * **Lombok** (for boilerplate code reduction)
    * **ModelMapper** (for DTO-Entity mapping)
    * **Validation API** (Jakarta Validation with Hibernate Validator)
    * **MySQL** (as the relational database)
* **Frontend:**
    * **HTML5**
    * **CSS3**
    * **jQuery** (for DOM manipulation and AJAX calls)

---

## Project Structure

The backend follows a standard layered architecture:

---

## Video Demonstration
Check out the full walkthrough of the system, including backend architecture and frontend integration:

[![Watch the video](https://img.youtube.com/vi/EneZuiyvUlQ/hqdefault.jpg)](https://www.youtube.com/watch?v=EneZuiyvUlQ)

*Click the image above to watch the demo on YouTube.*

---



