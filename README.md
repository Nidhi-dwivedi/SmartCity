# SmartCity Delhi — City Buddy for Delhi-NCR

SmartCity Delhi is a **City Buddy platform** for people moving to Delhi-NCR.  
It focuses on daily-life decisions: where to live, how to commute, how to spend less, and which zones fit your lifestyle.

This is **not** a tourist website.

---

## Why This Exists

Newcomers in Delhi-NCR need honest, practical guidance — not top-10 lists.  
This project turns city onboarding into a structured, human experience:

1. Pick your zone  
2. Learn commute basics  
3. Find budget food  
4. Explore weekends

---

## Core Features

- **Zones as lifestyles** (Delhi Core vs NCR Commuter Belt)
- **Zone personality** (tagline, best-for, commute reality, affordability)
- **Budget Finds** (eat under INR 200, cafes under INR 300, free hangouts, budget areas)
- **Commute guide** (metro, autos/cabs, buses, walking/cycling)
- **Onboarding flow** (step-by-step)
- **Explore + Google Maps**
- **Auth + Admin** (hotel CRUD)
- **Search with filters + ranking**

---

## Tech Stack

- Java 17
- Spring Boot + MVC
- Thymeleaf
- Spring Security
- JPA / Hibernate
- MySQL
- Google Maps JavaScript API
- CSS + JavaScript

---

## Quick Start

```powershell
# 1) Open project
cd C:\Users\nidhi\Desktop\smartcity

# 2) Create database
mysql -u root -p
CREATE DATABASE smart_city_db;
EXIT;

# 3) Seed data
mysql -u root -p smart_city_db < populate_db.sql

# 4) Build
.\mvnw.cmd clean package -DskipTests

# 5) Run
.\mvnw.cmd spring-boot:run
```

App runs at:
```
http://localhost:8082
```

---

## Required Environment Variables

Create a `.env` (ignored by git) or set these in your shell:

```
SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/smart_city_db
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=your_password
GOOGLE_MAPS_API_KEY=your_google_maps_api_key
```

---

## Key Routes

Public:
- `/` (public home)
- `/login`, `/register`

Authenticated:
- `/home`
- `/zones` (Delhi Core vs NCR)
- `/delhi` (explore hub)
- `/delhi/{zoneSlug}` (zone detail)
- `/budget-finds`
- `/commute`
- `/new-to-city`
- `/search`
- `/account`

Admin:
- `/admin/hotels`

---

## Project Structure (Templates)

```
templates/
  admin/
  fragments/
  pages/
    home/
    explore/
    zones/
    budget/
    commute/
    onboarding/
    auth/
    account/
    search/
```

---

## Docs

- `PROJECT_OVERVIEW.md` — product vision + features  
- `QUICKSTART.md` — setup + run  
- `DATABASE_SETUP.md` — schema + seed  
- `TESTING_GUIDE.md` — flows to verify  

---

## License

Private / internal project. Add a license if you plan to open-source it.
