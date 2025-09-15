# 📘 PDTS Backend (Spring Boot)

> **Important Notes**
> PTDS (Personnel Daily Tracking System) was developed during my BOTAŞ internship. The internship lasted 20 working days (25 August 2025 – 19 September 2025), so some parts of the code may be slightly over- or under-scoped.
> The application models several key company policies: the GATE system, CARD types, lateness PENALTIES, and PERSON types. These rules were implemented manually (no AI assistance), so any rough edges or design trade-offs are my own.
> I plan to keep maintaining the project and ship updates over time to improve coverage and code quality.

![Build](https://img.shields.io/badge/Java-17-007396) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-6DB33F) ![License](https://img.shields.io/badge/License-Private-inactive)

**PDTS (Personnel Daily Tracking System)** — REST API for staff, attendance and visitors.  
It powers the PDTS Web dashboard (charts, live timeline, profiles, reports).

---

##  Features
- Staff CRUD with roles (**ADMIN / MANAGER / EMPLOYEE**)
- Attendance with rich metadata:
  - **Gate IN**: building (A1/A2), floor (1–6), door (1–8)
  - **Gate OUT**: building (A1/A2), floor (1–6), door (1–8)
  - **Entry Type**: `OWN_CARD` / `TEMP_CARD`
  - **Lunch**: `lunchOut`, `lunchIn`
  - Late penalty after **09:30**
- Visitors with **host**, **purpose**, **company**, in/out times
- Seeder for demo/testing (≈30 staff, 10–15 logs/person, today’s visitors + last week)

---

##  Endpoints (summary)

Base URL: `http://localhost:8080`

```
GET  /api/staff
GET  /api/staff/{id}
POST /api/staff
PATCH /api/staff/{id}

GET  /api/attendance[?from=YYYY-MM-DD&to=YYYY-MM-DD&staffId=ID]
POST /api/attendance              # optional if you support manual writes

GET  /api/visitors
POST /api/visitors
```

### Sample shapes

**Staff**
```json
{
  "id": 12,
  "firstName": "Ahmet",
  "lastName": "Yilmaz",
  "email": "ahmet.yilmaz@botas.gov.tr",
  "phoneNumber": "05XXXXXXXXX",
  "department": "IT",
  "title": "Engineer",
  "tcKn": "XXXXXXXXXXX",
  "hireDate": "2024-01-15",
  "active": true,
  "role": "ADMIN|MANAGER|EMPLOYEE"
}
```

**Attendance**
```json
{
  "id": 345,
  "staffId": 12,
  "date": "2025-09-15",
  "entryType": "OWN_CARD|TEMP_CARD",
  "checkIn": "08:45",
  "lunchOut": "12:20",
  "lunchIn": "12:58",
  "checkOut": "18:05",
  "inBuilding": "A1", "inFloor": 5, "inDoor": 3,
  "outBuilding": "A2", "outFloor": 2, "outDoor": 7
}
```

**Visitor**
```json
{
  "id": 77,
  "name": "Visitor 3",
  "company": "Consultancy",
  "purpose": "Meeting",
  "date": "2025-09-15",
  "checkIn": "10:35",
  "checkOut": "12:05",
  "hostStaffId": 12
}
```

---

## Quick Start

### Requirements
- Java **17+**
- Maven **3.8+**
- (Optional) PostgreSQL if you don’t want H2

### Run (with seed)
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8080 --ptds.seed=true"
# Windows PowerShell alternative:
# $env:PTDS_SEED='true'; mvn spring-boot:run
```

### Package
```bash
mvn clean package
java -jar target/ptds-*.jar --ptds.seed=true
```

### Config (`application.properties`)
H2 example:
```properties
spring.datasource.url=jdbc:h2:file:./ptds-db
spring.datasource.driverClassName=org.h2.Driver
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true

# CORS (adjust for web app)
ptds.cors.allowed-origins=http://localhost:5173
```

Postgres example:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ptds
spring.datasource.username=ptds
spring.datasource.password=ptds
spring.jpa.hibernate.ddl-auto=update
```

### CORS
If frontend is `http://localhost:5173`, allow this origin in backend CORS.

---

##  Demo Auth
UI demo login used by the web app:
```
Email:    admin@botas.gov.tr
Password: Admin123!
```
(Endpoints are open for demo; add proper auth for production.)

---

##  Status & Penalty Logic
- **Late** if `checkIn > 09:30`
- **Early** minutes shown if before 09:30
- Status on a given date:
  - **At Work** = has `checkIn` and no `checkOut`, and not at lunch
  - **At Lunch** = `lunchOut` set and `lunchIn` missing
  - **Offsite** = otherwise

---

##  Data Seeder (what it creates)
- **30 staff** (mix of Admins/Managers/Employees)
- Per staff: **10–15** recent weekday logs (**check-in**, **lunch out/in**, **check-out**)
- Gate info for **IN/OUT** (A1/A2 building, floor 1–6, door 1–8)
- Entry types: majority **OWN_CARD**, some **TEMP_CARD**
- **Visitors**: live for **today** + rolling last week

> To re-seed, drop your DB (or delete H2 file) and run with `--ptds.seed=true` again.


---

##  Troubleshooting
- **Port 8080 in use** → run with `--server.port=8081` or kill the process on 8080.
- **No visitors** → make sure you ran with `--ptds.seed=true` and the frontend points to `VITE_API_URL`.
- **CORS** → add your web origin.
- **All Offsite** → verify system date & that today has attendance (seeder creates realistic weekday logs).
