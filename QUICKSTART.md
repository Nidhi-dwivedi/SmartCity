# SmartCity Delhi - Quick Start

## Purpose

SmartCity Delhi is a **City Buddy platform** for people moving to Delhi-NCR. It helps newcomers decide where to live, how to commute, how to spend less, and which zones fit their lifestyle.

---

## Requirements

- Java 17+
- MySQL 5.7+
- Maven 3.8+

---

## Setup (Windows PowerShell)

```powershell
# 1) Open project
cd C:\Users\nidhi\Desktop\smartcity

# 2) Create database
mysql -u root -p
CREATE DATABASE smart_city_db;
EXIT;

# 3) Build
.\mvnw.cmd clean package -DskipTests

# 4) Run
.\mvnw.cmd spring-boot:run
```

App runs at:
```
http://localhost:8082
```

Default admin:
```
admin / admin123
```

---

## Core Routes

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

## Data Loading

- `populate_db.sql` seeds zones, hotels, cafes, and attractions.
- `DataLoader` seeds zones if database is empty.

See `DATABASE_SETUP.md` for full data details.

---

## What to Check First

1. `/zones` shows Delhi Core vs NCR groups.
2. `/new-to-city` shows the 4-step onboarding flow.
3. `/budget-finds` shows budget sections and tips.
4. `/commute` shows commute education and zone-wise notes.
5. `/search` returns results with filters.

