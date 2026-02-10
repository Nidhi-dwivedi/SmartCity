# Database Population Guide

## Quick Setup

Follow these steps to populate your database with zones, hotels, attractions, and cafes data.

### Step 1: Open MySQL Command Line

```powershell
mysql -u root -p
# Enter your MySQL root password
```

### Step 2: Select the Database

```sql
CREATE DATABASE IF NOT EXISTS smart_city_db;
USE smart_city_db;
```

### Step 3: Populate data (two options)

Option A - Let the application load demo data automatically on startup (recommended):

- Start the application (`.\mvnw.cmd spring-boot:run` on Windows). The app's `DataLoader` will insert zones, hotels, cafes and attractions when the DB is empty.

Option B - Load via SQL script (manual):

```powershell
mysql -u root -p smart_city_db < C:\Users\nidhi\Desktop\smartcity\populate_db.sql
```

### Step 4: Verify Data Loaded

```sql
SELECT COUNT(*) FROM zones;       -- Expect 11
SELECT COUNT(*) FROM hotels;      -- Expect ~22
SELECT COUNT(*) FROM attractions; -- Expect ~23
SELECT COUNT(*) FROM cafes;       -- Expect ~25
SELECT COUNT(*) FROM users;       -- Depends on loader/script used
```

## Zone Schema Notes

The `zones` table now includes **City Buddy** fields:
- `tagline`
- `best_for`
- `commute_reality`
- `affordability_notes`
- `zone_type` (DELHI_CORE or NCR_COMMUTER)

If you manage the schema manually, make sure these columns exist. If you rely on JPA auto-DDL, they will be created automatically.

## Login Credentials

- Default admin: **admin / admin123**
- `populate_db.sql` also inserts `testuser` and `delhi_explorer`.

## Zones Included

Delhi (Core): New Delhi, Old Delhi, South Delhi, Dwarka, East Delhi, West Delhi

Delhi Commuter Belt (NCR): Noida, Greater Noida, Ghaziabad, Faridabad, Gurgaon


