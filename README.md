# Velocity — Order Management Platform

A full-stack portfolio project built with **Java 21, Spring Boot, Spring Security, JWT, Spring Data JPA, MySQL, Flyway, React, TypeScript and Vite**.

## What is included

- JWT authentication and role-based access (`ADMIN`, `MANAGER`, `CUSTOMER`)
- Product catalogue with search, category filtering, pagination and stock visibility
- Order creation with server-side price calculation and stock reservation
- Order lifecycle: `PENDING → CONFIRMED → PROCESSING → SHIPPED → DELIVERED`
- Cancellation with inventory restoration for eligible orders
- Dashboard metrics for revenue, orders, low-stock items and order statuses
- Order history, filtering, validation and centralized API error responses
- Flyway database migration, OpenAPI/Swagger docs, Docker MySQL and environment-based configuration
- React dashboard, product catalogue, order management and login screens

> Payments are represented as an internal payment status. No real payment gateway is connected. This keeps the project runnable without third-party credentials.

## Requirements

- JDK 21+
- Maven 3.9+
- Node.js 20+
- Docker Desktop (recommended) or MySQL 8+

## Run locally

### 1. Start MySQL

```bash
docker compose up -d
```

The compose file creates database `velocity_orders` and a development user. For a non-Docker MySQL instance, update the environment variables below.

### 2. Start the backend

Windows PowerShell:

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/velocity_orders"
$env:DB_USERNAME="velocity"
$env:DB_PASSWORD="velocity_dev_password"
$env:JWT_SECRET="replace-this-with-a-long-random-secret-key-32-chars-minimum"
mvn spring-boot:run
```

macOS/Linux:

```bash
export DB_URL="jdbc:mysql://localhost:3306/velocity_orders"
export DB_USERNAME="velocity"
export DB_PASSWORD="velocity_dev_password"
export JWT_SECRET="replace-this-with-a-long-random-secret-key-32-chars-minimum"
mvn spring-boot:run
```

Backend: `http://localhost:8080`  
Swagger: `http://localhost:8080/swagger-ui.html`  
Health: `http://localhost:8080/actuator/health`

Flyway creates the schema and seeds demo records on first startup.

### 3. Start the frontend

```bash
cd frontend
npm install
npm run dev
```

Open `http://localhost:5173`.

## Demo accounts

| Role | Email | Password |
|---|---|---|
| Admin | admin@velocity.dev | password |
| Manager | manager@velocity.dev | password |
| Customer | customer@velocity.dev | password |

Change these credentials and the JWT secret before deploying publicly. Demo accounts are seeded for local portfolio evaluation only.

## API overview

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/login` | Public |
| POST | `/api/auth/register` | Public |
| GET | `/api/products` | Authenticated |
| POST | `/api/products` | ADMIN, MANAGER |
| PUT | `/api/products/{id}` | ADMIN, MANAGER |
| DELETE | `/api/products/{id}` | ADMIN |
| POST | `/api/orders` | Authenticated |
| GET | `/api/orders/my` | CUSTOMER |
| GET | `/api/orders` | ADMIN, MANAGER |
| PATCH | `/api/orders/{id}/status` | ADMIN, MANAGER |
| PATCH | `/api/orders/{id}/cancel` | Order owner or ADMIN |
| GET | `/api/dashboard/summary` | ADMIN, MANAGER |

All protected endpoints require `Authorization: Bearer <token>`.

## Suggested GitHub repository description

**Velocity is a full-stack order management platform featuring JWT authentication, role-based access, inventory-aware order processing, analytics, and a React + Spring Boot architecture.**

## Before publishing

- Replace the development JWT secret and database passwords.
- Do not commit real credentials or `.env` files.
- Add screenshots to `docs/screenshots/` and link them here.
- Add your own name, repository URL and project screenshots.
- Run `mvn test` and `npm run build` before presenting it as complete.
