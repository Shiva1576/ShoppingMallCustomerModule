# Shopping Mall Management System – Customer Module

A Spring Boot RESTful backend service for managing customer profiles and order references in the **Shopping Mall Management System**. Built as part of the Fresh Grads Group Project using **Java 21**, **Spring Boot 4.2.0**, **Spring Data JPA**, and **PostgreSQL 16**.

---

## Features

- Full **CRUD** REST APIs for Customer management (`POST`, `GET`, `PUT`, `DELETE`).
- Layered architecture separating **Controller**, **Service**, **Repository**, and **Entity** layers.
- Automatic database schema generation and updates via Hibernate (`ddl-auto=update`).
- Unique email constraint enforcement at the database level.
- Support for customer **shipping address** (`shipping_address`) and order reference (`order_id`).
- Null-safe JSON deserialization with Jackson 3 in Spring Boot 4 using wrapper `Integer` types.

---

## Tech Stack

| Layer | Technology |
| :--- | :--- |
| **Language** | Java 21 |
| **Framework** | Spring Boot 4.2.0 (Spring Web, Spring Data JPA) |
| **ORM** | Hibernate |
| **Database** | PostgreSQL 16 (`shopping_mall_db`) |
| **Build Tool** | Maven |
| **Server** | Embedded Tomcat 11 (Port `8080`) |
| **API Testing** | Postman & pgAdmin 4 |

---

## Project Architecture

```text
Postman / Client
       │
       ▼
CustomerController   (HTTP routing & ResponseEntity)
       │
       ▼
ICustomerService / CustomerServiceImpl   (Business logic)
       │
       ▼
ICustomerRepository   (Spring Data JPA)
       │
       ▼
PostgreSQL 16   (shopping_mall_db.customers)
```

---

## Database Schema (`customers` table)

| Column | Java Field | Type | Constraints |
| :--- | :--- | :--- | :--- |
| `id` | `id` | `Integer` | Primary Key, Auto-increment (`IDENTITY`) |
| `name` | `name` | `String` | `NOT NULL` |
| `order_id` | `orderId` | `Integer` | Nullable |
| `phone` | `phone` | `String` | `NOT NULL`, max length `15` |
| `email` | `email` | `String` | `NOT NULL`, `UNIQUE` |
| `shipping_address` | `shippingAddress` | `String` | Max length `255` |

---

## REST API Endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint | Description | Status Code |
| :--- | :--- | :--- | :--- |
| `POST` | `/customers` | Create a new customer | `201 Created` |
| `GET` | `/customers` | Retrieve all customers | `200 OK` |
| `GET` | `/customers/{id}` | Search customer by ID | `200 OK` / `404 Not Found` |
| `PUT` | `/customers/{id}` | Update customer details | `200 OK` |
| `DELETE` | `/customers/{id}` | Delete a customer by ID | `200 OK` |

### Sample JSON Request (`POST /customers`)

```json
{
  "name": "Shiva Kumar",
  "orderId": 101,
  "phone": "9876543210",
  "email": "shiva@example.com",
  "shippingAddress": "Hyderabad, Telangana"
}
```

### Sample JSON Request (`PUT /customers/1`)

```json
{
  "id": 1,
  "name": "Shiva Kumar",
  "orderId": 101,
  "phone": "9876543210",
  "email": "shiva@example.com",
  "shippingAddress": "Hyderabad, Telangana"
}
```

---

## Getting Started

### Prerequisites

- Java 21 (JDK 21)
- Maven
- PostgreSQL 16
- Eclipse IDE / IntelliJ IDEA
- Postman (for API testing)

### Setup Instructions

1. **Clone the repository**
   ```bash
   git clone https://github.com/Shiva1576/ShoppingMallCustomerModule.git
   ```

2. **Create the PostgreSQL database**
   In pgAdmin 4 or `psql`, create a database named `shopping_mall_db`:
   ```sql
   CREATE DATABASE shopping_mall_db;
   ```

3. **Configure `application.properties`**
   Update `src/main/resources/application.properties` with your local PostgreSQL credentials:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/shopping_mall_db
   spring.datasource.username=your_postgres_username
   spring.datasource.password=your_postgres_password
   spring.jpa.hibernate.ddl-auto=update
   ```

4. **Run the application**
   Open the project in Eclipse and run `ShoppingMallCustomerModuleApplication.java` as a **Spring Boot App** / **Java Application**. The server starts on `http://localhost:8080`.

5. **Verify in Postman & pgAdmin 4**
   Use Postman to send `POST`, `GET`, `PUT`, and `DELETE` requests to `/customers`, and inspect the persisted rows in pgAdmin 4 via:
   ```sql
   SELECT * FROM public.customers;
   ```

---

## Notable Technical Fix

- **Jackson 3 / Spring Boot 4 Compatibility:** In Spring Boot 4.2.0, Jackson 3 rejects mapping `null` values to primitive `int` fields by default, which caused a `400 Bad Request` (`HttpMessageNotReadableException`) when omitting the auto-generated `id` in `POST` requests. Switching `id` from `int` to the wrapper class `Integer` resolved the issue cleanly.

---

## Future Scope

- Integrate with the **Shop**, **Order**, **Admin**, and **User** modules.
- Implement the remaining `ICustomerService` methods (`searchItem`, `orderItem`, `searchMall`, `cancelOrder`, `login`, `logOut`).
- Replace the raw `orderId` field with JPA entity relationships (`@OneToMany` / `@ManyToOne`).
- Add JUnit 5 & Mockito unit tests following the TDD approach.

---

## Author

- **Shiva Kumar Vardha** – [@Shiva1576](https://github.com/Shiva1576)
