# Finance Services

A **Spring Boot** backend application for managing users, financial transactions, and dashboards with **JWT-based authentication** and **role-based access control**.

This project is designed to demonstrate **REST API development**, **security with Spring Security & JWT**, and **role-based data management**.

---

## Features

* **User Authentication & Authorization**

  * Register users (`VIEWER` role by default)
  * Login with JWT token generation
* **Role-Based Access Control**

  * Roles: `VIEWER`, `ANALYST`, `ADMIN`
  * Access endpoints based on roles
* **Transaction Management**

  * Create, view, delete transactions
  * Filter by user, type, or category
* **Dashboard**

  * View summary: total income, total expense, net balance
* **Security**

  * JWT-based authentication
  * Stateless session management
* **Database**

  * H2 in-memory database for development/testing

---

## Technologies Used

| Component  | Technology                      |
| ---------- | ------------------------------- |
| Language   | Java 17                         |
| Framework  | Spring Boot 3                   |
| Security   | Spring Security, JWT            |
| Database   | H2 (in-memory)                  |
| Build Tool | Maven                           |
| Validation | Jakarta Validation (`@NotNull`) |

---

## Project Structure

```
finance-services/
├── src/main/java/com/finance/user_service/
│   ├── controller/       # REST controllers
│   ├── dto/              # Data Transfer Objects
│   ├── entity/           # JPA entities (User, Transaction, Role)
│   ├── repository/       # JPA repositories
│   ├── security/         # JWT filter & security config
│   └── service/          # Business logic
├── src/test/             # Unit tests
├── pom.xml               # Maven configuration
└── README.md
```

---

## Setup & Run

1. **Clone the repository**

```bash
git clone https://github.com/Balajianthati/finance-services.git
cd finance-services
```

2. **Build the project**

```bash
mvn clean install
```

3. **Run the application**

```bash
mvn spring-boot:run
```

4. **H2 Database Console (optional)**

```text
URL: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:testdb
User: sa
Password: (leave empty)
```

---

## API Endpoints

### Authentication

* **Register**: `POST /api/auth/register`
* **Login**: `POST /api/auth/login` → returns JWT token

### Transactions

* **Create**: `POST /api/transactions/create` (ADMIN only)
* **Get all**: `GET /api/transactions/` (ANALYST, ADMIN)
* **Get by user**: `GET /api/transactions/user/{userId}` (ANALYST, ADMIN)
* **Delete**: `DELETE /api/transactions/{id}` (ADMIN only)

### Dashboard

* **Summary**: `GET /api/dashboard/summary?userId={id}` (VIEWER, ANALYST, ADMIN)
  Returns total income, total expense, and net balance

---

## Usage Example (cURL)

**Login**

```bash
curl -X POST http://localhost:8080/api/auth/login \
-H "Content-Type: application/json" \
-d '{"username": "johndoe","password": "password123"}'
```

**Create Transaction**

```bash
curl -X POST http://localhost:8080/api/transactions/create \
-H "Authorization: Bearer <JWT_TOKEN>" \
-H "Content-Type: application/json" \
-d '{"amount":5000,"type":"INCOME","category":"Salary","notes":"March Salary","userId":1}'
```

**Dashboard Summary**

```bash
curl -X GET "http://localhost:8080/api/dashboard/summary?userId=1" \
-H "Authorization: Bearer <JWT_TOKEN>"
```

---

## Author

Balaji Anthati
mail:anthatibalaji04@gmail.com
github:https://github.com/Balajianthati
