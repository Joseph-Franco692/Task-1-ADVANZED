# Spring Boot Discount API

This repository contains a RESTful API built with Spring Boot. It was developed as an academic deliverable for the Advanced Programming course to demonstrate core software engineering principles, specifically focusing on Inversion of Control (IoC), Exception Handling, and HTTP Interceptors.

## 🚀 Features & Technical Concepts Demonstrated

### 1. Inversion of Control (IoC) & Dependency Injection
- **Decoupling:** The application uses interface-driven development. The `ProductoController` depends on the `DescuentoService` interface rather than a concrete class.
- **Constructor Injection:** Mandatory dependencies are injected via the constructor, ensuring immutability and adhering to Spring's best practices.

### 2. Global Exception Handling
- **Centralized Error Management:** Utilizes `@ControllerAdvice` to handle exceptions globally across all controllers.
- **Custom Exceptions:** Includes a `PrecioInvalidoException` to enforce business rules (e.g., price must be greater than 0).
- **HTTP Status Codes:** Properly maps exceptions to meaningful HTTP responses:
  - `400 Bad Request` for business logic violations and type mismatches.
  - `500 Internal Server Error` for unexpected backend failures.

### 3. HTTP Interceptors (Middleware)
- **Performance Timing:** Implements `HandlerInterceptor` to measure the exact processing time of each API request (time difference between `preHandle` and `afterCompletion`).
- **Request Logging:** Automatically intercepts and logs the requested URI for auditing purposes.
- **Scalability:** Registered globally via `WebMvcConfigurer` to monitor all `/api/**` endpoints.

---

## 🛠️ Technologies Used
- **Java 25** (or compatible version)
- **Spring Boot 3.x**
  - Spring Web (REST controllers)
- **Maven** (Dependency Management)

---

## 📂 Project Structure

```text
src/main/java/com/example/descuento/
├── config/
│   └── WebConfig.java                  # Registers the interceptors
├── exception/
│   ├── GlobalExceptionHandler.java     # @ControllerAdvice implementation
│   └── PrecioInvalidoException.java    # Custom business exception
├── interceptor/
│   └── TiempoEjecucionInterceptor.java # Middleware for logging & timing
├── service/
│   ├── DescuentoService.java           # Abstraction (Interface)
│   └── DescuentoVerano.java            # Concrete implementation
├── ProductoController.java             # REST Controller (@RestController)
└── DescuentoApplication.java           # Main application class