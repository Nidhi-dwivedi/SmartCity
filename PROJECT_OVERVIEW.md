# SmartCity Delhi - Project Documentation

## Project Overview

**SmartCity Delhi** is a City Buddy platform for people moving to Delhi-NCR. It is not a tourist site. The goal is to guide newcomers through real daily-life decisions: where to live, how to commute, how to spend less, and which zones fit their lifestyle.

**Target users:** students, fresh graduates, first-job employees, and people relocating alone.

**Product promise:** honest, local, practical guidance with a step-by-step onboarding flow.

---

## Core Features (Current)

### 1) City Buddy Onboarding
- Step-based flow: pick zone ? commute basics ? budget food ? weekend exploration.
- Friendly, human tone.

### 2) Zones As Lifestyles
- Zones split into **Delhi (Core)** and **Delhi Commuter Belt (NCR)**.
- Every zone includes: tagline, best-for, commute reality, affordability notes.

### 3) Budget Finds ?
- Eat under ?200
- Cafes under ?300
- Free / low-cost hangout spots
- Budget-friendly areas to live (content only)

### 4) Commute & Travel
- Metro basics (token vs card)
- Peak-hour reality and safety tips
- Autos/cabs and buses (honest pros/cons)
- Walking/cycling guidance
- Zone-wise commute notes

### 5) Explore & Maps
- Zone detail pages with hotels, cafes, attractions
- Google Maps markers and filtering

### 6) Auth + Admin
- User login and registration
- Admin CRUD for hotels

---

## Zone Philosophy

Delhi is more than the municipal boundary. NCR areas (Noida, Greater Noida, Ghaziabad, Faridabad, Gurgaon) are treated as daily-life zones because people commute into Delhi every day.

Zones are explicitly grouped into:
- **Delhi (Core)**
- **Delhi Commuter Belt (NCR)**

---

## Database Schema (Key Tables)

### zones
```
id (PK), name (UNIQUE), description, vibe, why_visit,
tagline, best_for, commute_reality, affordability_notes,
highlights (CSV), image, zone_type
```

### hotels / cafes / attractions
```
id (PK), name, description, rating, price_range,
address, latitude, longitude, top_pick, type, zone_id (FK)
```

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

## Key Routes

Public:
- `/` (public home)
- `/login`, `/register`

Authenticated:
- `/home`
- `/zones` (grouped zones)
- `/delhi` (explore hub)
- `/delhi/{zoneSlug}` (zone detail)
- `/budget-finds`
- `/commute`
- `/new-to-city`

Admin:
- `/admin/hotels`

---

## Status

The app now behaves like a **City Buddy onboarding platform** instead of a generic travel guide.


