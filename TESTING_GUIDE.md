# SmartCity Delhi - Testing Guide

## Start the App

```powershell
cd C:\Users\nidhi\Desktop\smartcity
.\mvnw.cmd spring-boot:run
```

Open:
```
http://localhost:8082
```

---

## User Flow Tests

### 1) Onboarding Flow
- Visit `/new-to-city` and confirm 4-step cards render.
- Open each step:
  - `/new-to-city/where-to-live`
  - `/new-to-city/commute-basics`
  - `/new-to-city/eat-cheap`
  - `/new-to-city/explore-weekends`

Expected:
- Steps render with friendly City Buddy tone.

### 2) Zones and Zone Personality
- Visit `/zones` and confirm **Delhi Core** vs **NCR** grouping.
- Open any zone from `/delhi/{zoneSlug}`.

Expected:
- Tagline, Best For, Commute Reality, Affordability Notes show.
- Zone theme colors differ by zone.

### 3) Budget Finds
- Visit `/budget-finds`.
- Confirm sections: Eat under ₹200, Cafes under ₹300, Free hangouts, Budget-friendly areas.

### 4) Commute
- Visit `/commute` and confirm zone-wise commute cards.
- Visit `/commute/metro`, `/commute/autos-cabs`, `/commute/buses`, `/commute/walking-cycling`.

Expected:
- Practical guidance blocks render (token vs card, safety, peak hours).

### 5) Search
- Visit `/search`.
- Search for “Noida”, filter by type = Hotels, budget = Premium.

Expected:
- Results are ranked by top picks then rating.

---

## Admin Tests

### 1) Admin Login
- Login with `admin / admin123`.

### 2) Hotel CRUD
- Go to `/admin/hotels`.
- Add, edit, delete a hotel.

Expected:
- Changes reflect in `/delhi/{zoneSlug}` hotel lists.

---

## Technical Checks

- Google Maps loads on zone detail pages.
- `.env` values are respected (port, DB, Maps key).
- No 404s from navbar links.

