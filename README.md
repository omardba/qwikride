# 🚲 QwikRide — Bike Sharing System

A full-stack bike sharing web application built with **Spring Boot** and **React**, featuring JWT authentication, role-based access control, and a clean responsive UI.

> Built as a portfolio project demonstrating full-stack skills: REST API design, Spring Security, JWT auth, React state management, and Tailwind CSS.

---

## 📸 Key Screens

| Screen | Description |
|--------|-------------|
| Login / Register | Clean auth forms with role selection (Rider or Operator) |
| Dashboard | Live stats: total bikes, available, rented |
| Bike Fleet | Filterable grid with rent/return actions for riders |
| My Rentals | Full rental history with duration tracking |
| Operator Panel | Add bikes + change status from a management table |

---

## 🛠 Tech Stack

### Backend
| Technology | Purpose |
|------------|---------|
| Spring Boot 3.2 | REST API framework |
| Spring Security | Authentication & authorization |
| JWT (jjwt 0.12) | Stateless token-based auth |
| Spring Data JPA | Database ORM |
| H2 / MySQL | Database (H2 for dev, MySQL for prod) |
| Lombok | Boilerplate reduction |
| Maven | Build tool |

### Frontend
| Technology | Purpose |
|------------|---------|
| React 18 + Vite | UI framework & build tool |
| React Router v6 | Client-side routing |
| Axios | HTTP client with JWT interceptor |
| Tailwind CSS | Utility-first styling |
| Context API | Global auth state |

---

## 🏗 Project Structure

```
qwikride/
├── backend/
│   ├── pom.xml
│   └── src/main/java/com/qwikride/
│       ├── QwikRideApplication.java
│       ├── config/
│       │   ├── SecurityConfig.java        # Spring Security + JWT filter wiring
│       │   ├── GlobalExceptionHandler.java
│       │   └── DataSeeder.java            # Seed bikes on startup
│       ├── controller/
│       │   ├── AuthController.java        # POST /api/auth/**
│       │   ├── BikeController.java        # GET|POST|PUT /api/bikes/**
│       │   └── RentalController.java      # POST|GET /api/rentals/**
│       ├── dto/
│       │   ├── AuthDto.java
│       │   ├── BikeDto.java
│       │   └── RentalDto.java
│       ├── entity/
│       │   ├── User.java
│       │   ├── Bike.java
│       │   └── Rental.java
│       ├── repository/
│       │   ├── UserRepository.java
│       │   ├── BikeRepository.java
│       │   └── RentalRepository.java
│       ├── security/
│       │   ├── JwtUtil.java               # Token generation & validation
│       │   ├── JwtAuthenticationFilter.java
│       │   └── CustomUserDetailsService.java
│       └── service/
│           ├── AuthService.java
│           ├── BikeService.java
│           └── RentalService.java
│
└── frontend/
    ├── index.html
    ├── vite.config.js
    ├── tailwind.config.js
    └── src/
        ├── App.jsx                        # Routes
        ├── main.jsx
        ├── index.css
        ├── api/
        │   ├── axiosConfig.js             # Axios instance + JWT interceptor
        │   └── services.js                # API call functions
        ├── components/
        │   ├── Alert.jsx
        │   ├── Navbar.jsx
        │   ├── ProtectedRoute.jsx
        │   └── Spinner.jsx
        ├── context/
        │   └── AuthContext.jsx            # Global auth state
        └── pages/
            ├── LoginPage.jsx
            ├── RegisterPage.jsx
            ├── DashboardPage.jsx
            ├── BikesPage.jsx
            ├── MyRentalsPage.jsx
            └── OperatorPage.jsx
```

---

## 🔐 API Endpoints

### Auth (Public)
```
POST /api/auth/register   — Register new user
POST /api/auth/login      — Login & receive JWT
```

### Bikes
```
GET  /api/bikes            — All authenticated users
POST /api/bikes            — OPERATOR only
PUT  /api/bikes/{id}/status — OPERATOR only
```

### Rentals
```
POST /api/rentals/start/{bikeId}  — RIDER only
POST /api/rentals/return/{bikeId} — RIDER only
GET  /api/rentals/my              — RIDER only
```

---

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Node.js 18+
- Maven 3.8+

---

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/qwikride.git
cd qwikride
```

---

### 2. Run the Backend

```bash
cd backend
./mvnw spring-boot:run        # Linux/macOS
mvnw.cmd spring-boot:run      # Windows
```

The API starts at `http://localhost:8080`

**H2 Console** (dev only): `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:qwikridedb`
- Username: `sa` | Password: *(empty)*

---

### 3. Run the Frontend

```bash
cd frontend
npm install
npm run dev
```

The UI starts at `http://localhost:5173`

---

### 4. Switch to MySQL (Production)

1. Create a database: `CREATE DATABASE qwikridedb;`
2. In `application.properties`, comment out the H2 block and uncomment the MySQL block
3. Fill in your MySQL credentials
4. Change `spring.jpa.hibernate.ddl-auto=create-drop` to `update`

---

## 🧪 Example API Requests

### Register a Rider
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Jane Doe",
    "email": "jane@example.com",
    "password": "secret123",
    "role": "ROLE_RIDER"
  }'
```

### Register an Operator
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Ops",
    "email": "john@example.com",
    "password": "secret123",
    "role": "ROLE_OPERATOR"
  }'
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email": "jane@example.com", "password": "secret123"}'
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "email": "jane@example.com",
  "name": "Jane Doe",
  "role": "ROLE_RIDER"
}
```

### Get All Bikes (Authenticated)
```bash
curl -X GET http://localhost:8080/api/bikes \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### Rent a Bike (Rider)
```bash
curl -X POST http://localhost:8080/api/rentals/start/1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### Return a Bike (Rider)
```bash
curl -X POST http://localhost:8080/api/rentals/return/1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

### Add a Bike (Operator)
```bash
curl -X POST http://localhost:8080/api/bikes \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer OPERATOR_JWT_TOKEN" \
  -d '{"code": "QR-010", "model": "Trek FX 5", "location": "North Dock"}'
```

### Update Bike Status (Operator)
```bash
curl -X PUT http://localhost:8080/api/bikes/1/status \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer OPERATOR_JWT_TOKEN" \
  -d '{"status": "MAINTENANCE"}'
```

---

## 👥 Roles & Permissions

| Endpoint | RIDER | OPERATOR |
|----------|-------|----------|
| Register / Login | ✅ | ✅ |
| View all bikes | ✅ | ✅ |
| Rent a bike | ✅ | ❌ |
| Return a bike | ✅ | ❌ |
| View own rentals | ✅ | ❌ |
| Add a bike | ❌ | ✅ |
| Update bike status | ❌ | ✅ |

---

## 📸 Screenshots to Take

1. **Login page** — clean auth screen with QwikRide branding
2. **Register page** — role selector (Rider vs Operator)
3. **Rider Dashboard** — stats cards showing fleet overview
4. **Bikes page** — grid of bikes with status badges and Rent buttons
5. **My Rentals** — rental history with duration tracking
6. **Operator Panel** — Add Bike form + fleet management table
7. **Mobile view** — responsive layout on narrow screen

---

## 🌟 Features

- ✅ JWT authentication (stateless, secure)
- ✅ Role-based access control (RIDER vs OPERATOR)
- ✅ Protected frontend routes
- ✅ Form validation (frontend + backend)
- ✅ Loading states on all async operations
- ✅ Global error handling
- ✅ Auto token attachment via Axios interceptor
- ✅ Auto logout on token expiry (401 response)
- ✅ Sample data seeded on startup
- ✅ Clean responsive UI with Tailwind CSS
- ✅ H2 console for dev database inspection

---

## 👤 Author

Built by **[Your Name]** as a portfolio project.

- GitHub: [@yourhandle](https://github.com/yourhandle)
- LinkedIn: [yourprofile](https://linkedin.com/in/yourprofile)

---

## 📄 License

MIT License — feel free to use this as a template for your own projects.
