// package com.smartcity.smartcity.config;

// import com.smartcity.smartcity.model.*;
// import com.smartcity.smartcity.repository.*;
// import org.springframework.boot.CommandLineRunner;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.crypto.password.PasswordEncoder;

// import java.util.*;

// /**
//  * DataLoader - Automatically populate database on application startup
//  * 
//  * This loader creates:
//  * - 3 test users
//  * - 11 zones across Delhi NCR
//  * - 22 hotels
//  * - 23 attractions
//  * - 25 cafes
//  * 
//  * Data only loads if database is empty to avoid duplicates.
//  */
// @Configuration
// public class DataLoader {

//     @Bean
//     CommandLineRunner loadData(
//             UserRepository userRepo,
//             ZoneRepository zoneRepo,
//             HotelRepository hotelRepo,
//             AttractionRepository attractionRepo,
//             CafeRepository cafeRepo,
//             PasswordEncoder encoder) {
        
//         return args -> {
//             // Only load if database is empty
//             if (zoneRepo.count() > 0) {
//                 System.out.println("✓ Database already loaded");
//                 return;
//             }

//             System.out.println("Loading initial data...");

//             // Create zones first
//             List<Zone> zones = createZones();
//             zoneRepo.saveAll(zones);
//             System.out.println("✓ Loaded " + zones.size() + " zones");

//             // Create users
//             createUsers(userRepo, encoder);
//             System.out.println("✓ Loaded users");

//             // Get zones for reference
//             Map<String, Zone> zoneMap = new HashMap<>();
//             zones.forEach(z -> zoneMap.put(z.getName(), z));

//             // Create hotels
//             List<Hotel> hotels = createHotels(zoneMap);
//             hotelRepo.saveAll(hotels);
//             System.out.println("✓ Loaded " + hotels.size() + " hotels");

//             // Create attractions
//             List<Attraction> attractions = createAttractions(zoneMap);
//             attractionRepo.saveAll(attractions);
//             System.out.println("✓ Loaded " + attractions.size() + " attractions");

//             // Create cafes
//             List<Cafe> cafes = createCafes(zoneMap);
//             cafeRepo.saveAll(cafes);
//             System.out.println("✓ Loaded " + cafes.size() + " cafes");

//             System.out.println("✅ All data loaded successfully!");
//         };
//     }

//     private void createUsers(UserRepository repo, PasswordEncoder encoder) {
//         if (repo.findByUsername("testuser").isEmpty()) {
//             repo.save(new User("testuser", encoder.encode("password123"), "USER"));
//         }
//         if (repo.findByUsername("admin").isEmpty()) {
//             repo.save(new User("admin", encoder.encode("password123"), "ADMIN"));
//         }
//         if (repo.findByUsername("delhi_explorer").isEmpty()) {
//             repo.save(new User("delhi_explorer", encoder.encode("password123"), "USER"));
//         }
//     }

//     private List<Zone> createZones() {
//         List<Zone> zones = new ArrayList<>();

//         zones.add(createZone("New Delhi", 
//             "The heart of Delhi featuring government buildings, monuments, and cultural landmarks.",
//             "Heritage & Governance",
//             "Experience the political and historical center of India. From India Gate to Rashtrapati Bhavan, New Delhi showcases iconic architecture and important monuments.",
//             "Culture, Heritage, Monuments, Shopping, Dining",
//             "new-delhi.jpg"));

//         zones.add(createZone("Old Delhi",
//             "Historic walled city with narrow lanes, traditional bazaars, and centuries-old mosques.",
//             "Chaotic & Authentic",
//             "Dive into the chaos and charm of Old Delhi. Jama Masjid, Red Fort, and Chandni Chowk are legendary for street food and textiles.",
//             "Street Food, Bazaars, Culture, History, Photography",
//             "old-delhi.jpg"));

//         zones.add(createZone("South Delhi",
//             "Upscale residential and commercial hub with trendy restaurants, malls, and green spaces.",
//             "Modern & Sophisticated",
//             "Discover Delhi's trendiest neighborhoods with high-end dining, boutique shopping, and art galleries.",
//             "Nightlife, Dining, Shopping, Art, Parks",
//             "south-delhi.jpg"));

//         zones.add(createZone("Dwarka",
//             "Modern suburban area with religious significance, shopping centers, and residential development.",
//             "Spiritual & Urban",
//             "Visit Dwarkadhish Temple and experience modern Delhi infrastructure with spiritual and shopping experiences.",
//             "Temples, Shopping, Family, Parks, Modern Architecture",
//             "dwarka.jpg"));

//         zones.add(createZone("East Delhi",
//             "Vibrant eastern area with markets, temples, and local culture. Home to Laxmi Nagar and Preet Vihar.",
//             "Local & Cultural",
//             "Experience authentic Delhi lifestyle away from tourist crowds with traditional bazaars and street food.",
//             "Markets, Temples, Street Food, Culture, Shopping",
//             "east-delhi.jpg"));

//         zones.add(createZone("West Delhi",
//             "Developing area with industrial zones, shopping malls, and residential complexes.",
//             "Urban & Accessible",
//             "Explore Delhi's growing west side with modern facilities and local markets.",
//             "Shopping, Markets, Dining, Transport Hub, Local Life",
//             "west-delhi.jpg"));

//         zones.add(createZone("Noida",
//             "Tech hub and satellite city with malls, restaurants, and entertainment venues.",
//             "Contemporary & Cosmopolitan",
//             "Home to tech parks, mega malls, and diverse international cuisine in modern settings.",
//             "Tech Hub, Shopping, Dining, Entertainment, Parks",
//             "noida.jpg"));

//         zones.add(createZone("Greater Noida",
//             "Industrial and residential growth center with upcoming entertainment and sports facilities.",
//             "Emerging & Spacious",
//             "Discover spacious layouts and emerging entertainment options with sports complexes.",
//             "Sports, Parks, Family Zones, Shopping, Residential",
//             "greater-noida.jpg"));

//         zones.add(createZone("Ghaziabad",
//             "Historic city near Delhi with temples, electronics markets, and local bazaars.",
//             "Historic & Commercial",
//             "Visit historic temples and famous electronics markets with authentic Uttar Pradesh culture.",
//             "Temples, Electronics Markets, Bazaars, History, Culture",
//             "ghaziabad.jpg"));

//         zones.add(createZone("Faridabad",
//             "Industrial city with parks, sports facilities, and religious sites.",
//             "Industrial & Recreational",
//             "Experience Faridabad's quieter charm with lakes, parks, and temples for weekend getaways.",
//             "Parks, Lakes, Temples, Sports, Weekend Getaway",
//             "faridabad.jpg"));

//         zones.add(createZone("Gurgaon",
//             "Financial district and luxury shopping destination with world-class restaurants and hotels.",
//             "Upscale & Global",
//             "Premium addresses for luxury shopping, fine dining, and modern living experiences.",
//             "Luxury Shopping, Fine Dining, Corporate Culture, Nightlife",
//             "gurgaon.jpg"));

//         return zones;
//     }

//     private Zone createZone(String name, String desc, String vibe, String whyVisit, String highlights, String image) {
//         Zone z = new Zone(name, desc, image);
//         z.setVibe(vibe);
//         z.setWhyVisit(whyVisit);
//         z.setHighlights(highlights);
//         return z;
//     }

//     private List<Hotel> createHotels(Map<String, Zone> zones) {
//         List<Hotel> hotels = new ArrayList<>();

//         // New Delhi
//         hotels.add(createHotel("Taj New Delhi", "Historic luxury hotel overlooking Rajpath", 4.8, zones.get("New Delhi"), 28.6265, 77.2114, "Luxury", true));
//         hotels.add(createHotel("The Oberoi New Delhi", "Five-star with fine dining and spa", 4.7, zones.get("New Delhi"), 28.6203, 77.2130, "Luxury", true));
//         hotels.add(createHotel("ITC Maurya Sheraton", "Luxury resort-style hotel", 4.6, zones.get("New Delhi"), 28.6161, 77.2156, "Luxury", false));
//         hotels.add(createHotel("Hotel Thirty Three", "Boutique budget hotel", 3.8, zones.get("New Delhi"), 28.6180, 77.2140, "Budget", false));

//         // Old Delhi
//         hotels.add(createHotel("Metropolis Hotel", "Heritage hotel near Jama Masjid with rooftop views", 3.5, zones.get("Old Delhi"), 28.6565, 77.2300, "Budget", true));
//         hotels.add(createHotel("The Grand Deepali", "Mid-range with traditional architecture", 3.7, zones.get("Old Delhi"), 28.6540, 77.2310, "Mid", false));

//         // South Delhi
//         hotels.add(createHotel("Pullman New Delhi Aerocity", "Modern 4-star with city views", 4.4, zones.get("South Delhi"), 28.5700, 77.2920, "Premium", true));
//         hotels.add(createHotel("The Leela New Delhi", "Upscale resort with gardens and pools", 4.9, zones.get("South Delhi"), 28.5501, 77.2536, "Luxury", true));
//         hotels.add(createHotel("Bloomroom Boutique Hotel", "Charming small hotel", 4.1, zones.get("South Delhi"), 28.5650, 77.2760, "Mid", false));

//         // Dwarka
//         hotels.add(createHotel("Radisson Blu Dwarka", "Business 4-star near temple", 4.3, zones.get("Dwarka"), 28.5900, 77.0450, "Premium", true));
//         hotels.add(createHotel("Stay Simple Dwarka", "Budget hotel with basic amenities", 3.6, zones.get("Dwarka"), 28.5920, 77.0460, "Budget", false));

//         // East Delhi
//         hotels.add(createHotel("The Grand Delhi", "Mid-range in Laxmi Nagar", 3.8, zones.get("East Delhi"), 28.5680, 77.2960, "Mid", false));

//         // West Delhi
//         hotels.add(createHotel("Hotel Rajouri Garden", "Budget with good connectivity", 3.5, zones.get("West Delhi"), 28.6500, 77.0640, "Budget", false));

//         // Noida
//         hotels.add(createHotel("Novotel Noida City Centre", "Contemporary with rooftop bar", 4.2, zones.get("Noida"), 28.5850, 77.3680, "Premium", true));
//         hotels.add(createHotel("Hotel Gold Leaf", "Budget-friendly", 3.7, zones.get("Noida"), 28.5900, 77.3650, "Budget", false));

//         // Greater Noida
//         hotels.add(createHotel("StayOkay Greater Noida", "Comfortable mid-range", 3.9, zones.get("Greater Noida"), 28.4750, 77.5340, "Mid", true));

//         // Ghaziabad
//         hotels.add(createHotel("Radisson Blu Ghaziabad", "Premium with business facilities", 4.1, zones.get("Ghaziabad"), 28.6692, 77.4060, "Premium", true));
//         hotels.add(createHotel("Hotel Ghaziabad Pride", "Budget hotel", 3.4, zones.get("Ghaziabad"), 28.6700, 77.4070, "Budget", false));

//         // Faridabad
//         hotels.add(createHotel("Radisson Blu Faridabad", "Upscale with wellness", 4.3, zones.get("Faridabad"), 28.4089, 77.3178, "Premium", true));

//         // Gurgaon
//         hotels.add(createHotel("JW Marriott Gurgaon", "Luxury 5-star property", 4.8, zones.get("Gurgaon"), 28.4595, 77.0589, "Luxury", true));
//         hotels.add(createHotel("Leela Gurgaon", "Ultra-luxury resort", 4.9, zones.get("Gurgaon"), 28.4435, 77.0845, "Luxury", true));

//         return hotels;
//     }

//     private Hotel createHotel(String name, String desc, double rating, Zone zone, double lat, double lon, String price, boolean topPick) {
//         Hotel h = new Hotel();
//         h.setName(name);
//         h.setDescription(desc);
//         h.setRating(rating);
//         h.setZone(zone);
//         h.setLatitude(lat);
//         h.setLongitude(lon);
//         h.setPriceRange(price);
//         h.setTopPick(topPick);
//         return h;
//     }

//     private List<Attraction> createAttractions(Map<String, Zone> zones) {
//         List<Attraction> attractions = new ArrayList<>();

//         // New Delhi
//         attractions.add(createAttraction("India Gate", "Iconic war memorial", 4.7, zones.get("New Delhi"), 28.6129, 77.2295, "Free", true));
//         attractions.add(createAttraction("Rashtrapati Bhavan", "Official residence with architecture", 4.5, zones.get("New Delhi"), 28.6189, 77.1996, "Budget", true));
//         attractions.add(createAttraction("National Museum", "Indian art and artifacts", 4.3, zones.get("New Delhi"), 28.6177, 77.2224, "Budget", false));
//         attractions.add(createAttraction("Lodhi Gardens", "15th-century garden complex", 4.6, zones.get("New Delhi"), 28.5933, 77.2187, "Free", true));

//         // Old Delhi
//         attractions.add(createAttraction("Red Fort (Lal Qila)", "UNESCO World Heritage Site", 4.6, zones.get("Old Delhi"), 28.6562, 77.2410, "Budget", true));
//         attractions.add(createAttraction("Jama Masjid", "India's largest mosque", 4.5, zones.get("Old Delhi"), 28.6565, 77.2309, "Budget", true));
//         attractions.add(createAttraction("Chandni Chowk Street Market", "Historic market street", 4.4, zones.get("Old Delhi"), 28.6510, 77.2305, "Budget", true));

//         // South Delhi
//         attractions.add(createAttraction("Hauz Khas Village", "Lake views with galleries and bars", 4.5, zones.get("South Delhi"), 28.5555, 77.2700, "Free", true));
//         attractions.add(createAttraction("Mehrauli Archeological Park", "Ancient monuments and ruins", 4.2, zones.get("South Delhi"), 28.5240, 77.2639, "Budget", false));
//         attractions.add(createAttraction("Garden of Five Senses", "Modern theme park", 4.1, zones.get("South Delhi"), 28.5210, 77.2790, "Mid", false));

//         // Dwarka
//         attractions.add(createAttraction("Dwarkadhish Temple", "Ancient Krishna temple", 4.4, zones.get("Dwarka"), 28.5867, 77.0445, "Free", true));
//         attractions.add(createAttraction("Dwarka Metro Station", "Modern transport hub", 3.9, zones.get("Dwarka"), 28.5885, 77.0455, "Free", false));

//         // East Delhi
//         attractions.add(createAttraction("Raj Ghat", "Holy Kali temple", 4.3, zones.get("East Delhi"), 28.5700, 77.3050, "Free", true));
//         attractions.add(createAttraction("Laxmi Nagar Market", "Traditional market", 4.0, zones.get("East Delhi"), 28.5680, 77.2960, "Free", false));

//         // West Delhi
//         attractions.add(createAttraction("Rajouri Garden Market", "Bustling market", 3.8, zones.get("West Delhi"), 28.6500, 77.0640, "Free", false));

//         // Noida
//         attractions.add(createAttraction("Phoenix Market City", "Shopping mall with 300+ brands", 4.3, zones.get("Noida"), 28.5850, 77.3680, "Free", true));
//         attractions.add(createAttraction("DLF Mall of India", "Entertainment complex", 4.2, zones.get("Noida"), 28.5900, 77.3650, "Free", true));

//         // Greater Noida
//         attractions.add(createAttraction("Sports City Complex", "Multi-sport facility", 4.1, zones.get("Greater Noida"), 28.4750, 77.5340, "Mid", true));

//         // Ghaziabad
//         attractions.add(createAttraction("Raj Ghat Temple", "Historic temple", 4.2, zones.get("Ghaziabad"), 28.6692, 77.4060, "Free", true));
//         attractions.add(createAttraction("Ghaziabad Electronics Market", "Tech gadgets market", 4.0, zones.get("Ghaziabad"), 28.6700, 77.4070, "Free", false));

//         // Faridabad
//         attractions.add(createAttraction("Surajkund Lake", "Scenic lake with trails", 4.1, zones.get("Faridabad"), 28.4089, 77.3178, "Free", true));
//         attractions.add(createAttraction("Badkhal Lake", "Historical reservoir", 3.9, zones.get("Faridabad"), 28.3850, 77.3550, "Free", false));

//         // Gurgaon
//         attractions.add(createAttraction("Kingdom of Dreams", "Entertainment complex", 4.3, zones.get("Gurgaon"), 28.4529, 77.0752, "Premium", true));
//         attractions.add(createAttraction("Ambience Mall & Cyber Hub", "Shopping and dining", 4.2, zones.get("Gurgaon"), 28.4595, 77.0645, "Mid", false));
//         attractions.add(createAttraction("MGF Metropolitan Mall", "Premium shopping", 4.4, zones.get("Gurgaon"), 28.4600, 77.0700, "Premium", true));

//         return attractions;
//     }

//     private Attraction createAttraction(String name, String desc, double rating, Zone zone, double lat, double lon, String price, boolean topPick) {
//         Attraction a = new Attraction();
//         a.setName(name);
//         a.setDescription(desc);
//         a.setRating(rating);
//         a.setZone(zone);
//         a.setLatitude(lat);
//         a.setLongitude(lon);
//         a.setPriceRange(price);
//         a.setTopPick(topPick);
//         return a;
//     }

//     private List<Cafe> createCafes(Map<String, Zone> zones) {
//         List<Cafe> cafes = new ArrayList<>();

//         // New Delhi
//         cafes.add(createCafe("Café Turtle", "Indie café with organic coffee", 4.4, zones.get("New Delhi"), 28.6145, 77.2245, "Budget", true));
//         cafes.add(createCafe("Eatopia", "Healthy food and smoothies", 4.2, zones.get("New Delhi"), 28.6180, 77.2160, "Mid", false));
//         cafes.add(createCafe("The Big Chill Café", "Italian pastas and desserts", 4.3, zones.get("New Delhi"), 28.6170, 77.2220, "Mid", false));

//         // Old Delhi
//         cafes.add(createCafe("Paranthewaligulli", "Famous paratha street", 4.6, zones.get("Old Delhi"), 28.6480, 77.2285, "Budget", true));
//         cafes.add(createCafe("Jalebi Chur Chur", "Traditional sweets", 4.5, zones.get("Old Delhi"), 28.6455, 77.2310, "Budget", true));
//         cafes.add(createCafe("Karim's Restaurant", "Mughlai cuisine since 1913", 4.5, zones.get("Old Delhi"), 28.6520, 77.2340, "Mid", true));

//         // South Delhi
//         cafes.add(createCafe("Third Wave Coffee", "Specialty coffee roastery", 4.5, zones.get("South Delhi"), 28.5580, 77.2705, "Mid", true));
//         cafes.add(createCafe("The Loopholes Café", "Quirky indie café", 4.3, zones.get("South Delhi"), 28.5560, 77.2690, "Budget", false));
//         cafes.add(createCafe("Smoke House Deli", "Premium European deli", 4.4, zones.get("South Delhi"), 28.5560, 77.2715, "Premium", true));

//         // Dwarka
//         cafes.add(createCafe("Café Cappuccino", "Family-friendly café", 3.9, zones.get("Dwarka"), 28.5900, 77.0440, "Budget", false));
//         cafes.add(createCafe("Chai Café Dwarka", "Traditional chai shop", 3.7, zones.get("Dwarka"), 28.5920, 77.0460, "Budget", true));

//         // East Delhi
//         cafes.add(createCafe("Local Chai Spot", "Street chai stall", 3.8, zones.get("East Delhi"), 28.5700, 77.2960, "Budget", false));
//         cafes.add(createCafe("Laxmi Nagar Treats", "Traditional sweets and tea", 3.9, zones.get("East Delhi"), 28.5680, 77.2980, "Budget", true));

//         // West Delhi
//         cafes.add(createCafe("West Delhi Café", "North Indian food", 3.6, zones.get("West Delhi"), 28.6500, 77.0640, "Budget", false));

//         // Noida
//         cafes.add(createCafe("Starbucks Noida", "Premium coffee chain", 3.8, zones.get("Noida"), 28.5850, 77.3680, "Mid", false));
//         cafes.add(createCafe("Café Mocha Noida", "Good coffee and snacks", 4.1, zones.get("Noida"), 28.5870, 77.3650, "Budget", true));
//         cafes.add(createCafe("The Coffee Bean & Tea Leaf", "Premium beverages", 3.9, zones.get("Noida"), 28.5840, 77.3700, "Mid", false));

//         // Greater Noida
//         cafes.add(createCafe("Greater Noida Café", "Modern comfortable café", 3.8, zones.get("Greater Noida"), 28.4750, 77.5340, "Budget", true));

//         // Ghaziabad
//         cafes.add(createCafe("Chai Express Ghaziabad", "Quick service café", 3.5, zones.get("Ghaziabad"), 28.6692, 77.4060, "Budget", false));
//         cafes.add(createCafe("Ghaziabad Coffee House", "Traditional coffee shop", 3.7, zones.get("Ghaziabad"), 28.6700, 77.4070, "Budget", true));

//         // Faridabad
//         cafes.add(createCafe("Surajkund Café", "Lakeside café", 3.9, zones.get("Faridabad"), 28.4089, 77.3178, "Budget", true));

//         // Gurgaon
//         cafes.add(createCafe("Café Coffee Day - Cyber Hub", "Modern coffee outlet", 3.9, zones.get("Gurgaon"), 28.4592, 77.0648, "Mid", false));
//         cafes.add(createCafe("Brew Café Gurgaon", "Artisanal café", 4.4, zones.get("Gurgaon"), 28.4580, 77.0660, "Mid", true));
//         cafes.add(createCafe("The Artisan Café", "Premium specialty coffee", 4.3, zones.get("Gurgaon"), 28.4590, 77.0670, "Premium", true));

//         return cafes;
//     }

//     private Cafe createCafe(String name, String desc, double rating, Zone zone, double lat, double lon, String price, boolean topPick) {
//         Cafe c = new Cafe();
//         c.setName(name);
//         c.setDescription(desc);
//         c.setRating(rating);
//         c.setZone(zone);
//         c.setLatitude(lat);
//         c.setLongitude(lon);
//         c.setPriceRange(price);
//         c.setTopPick(topPick);
//         return c;
//     }
// }


package com.smartcity.smartcity.config;

import com.smartcity.smartcity.model.Zone;
import com.smartcity.smartcity.model.ZoneType;
import com.smartcity.smartcity.repository.ZoneRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadZones(ZoneRepository zoneRepository) {
        return args -> {

            if (zoneRepository.count() == 0) {

                // --- DELHI CORE ---
                zoneRepository.save(createZone(
                        "New Delhi",
                        "Capital core with monuments, governance landmarks, and historic greens.",
                        "Heritage & Order",
                        "For newcomers, this zone explains why Delhi is Delhi. Wide roads, iconic monuments, and a calm, formal vibe.",
                        "Big monuments, calm streets",
                        "First-time movers, history lovers, office workers",
                        "Metro access is strong but last-mile can be a walk in the sun.",
                        "Mid to premium rents; shared flats ease the cost.",
                        "Culture, Heritage, Monuments, Parks, Governance",
                        "new-delhi.jpg",
                        ZoneType.DELHI_CORE
                ));

                zoneRepository.save(createZone(
                        "Old Delhi",
                        "Historic heart of Delhi known for food, markets, and culture.",
                        "Chaotic & Authentic",
                        "If you want the real, messy, delicious Delhi, start here. You will love it or feel overwhelmed. Both are valid.",
                        "Food heaven, chaos, history",
                        "Foodies, photographers, culture explorers",
                        "Crowds and traffic. Metro helps but lanes are walk-only.",
                        "Stay short-term; living here is intense for first-timers.",
                        "Street Food, Bazaars, Culture, History, Photography",
                        "old-delhi.jpg",
                        ZoneType.DELHI_CORE
                ));

                zoneRepository.save(createZone(
                        "South Delhi",
                        "Leafy neighborhoods with cafes, markets, parks, and nightlife.",
                        "Lifestyle & Cafes",
                        "Great for a balanced routine: study, work, and unwind in the same area.",
                        "Cafes, parks, and vibe",
                        "Students, professionals, creators",
                        "Great metro coverage with easy last-mile autos.",
                        "Higher rents. Shared apartments are the norm.",
                        "Nightlife, Dining, Shopping, Art, Parks",
                        "south-delhi.jpg",
                        ZoneType.DELHI_CORE
                ));

                zoneRepository.save(createZone(
                        "Dwarka",
                        "Suburban grid with residential sectors, temples, and mall clusters.",
                        "Spacious & Quiet",
                        "Dwarka is calmer and organized. Great if you want peace and predictability.",
                        "Quiet, planned, family friendly",
                        "Families, remote workers, calm seekers",
                        "Metro works well, but distances inside Dwarka are long.",
                        "Better rent per square foot than central zones.",
                        "Temples, Shopping, Family, Parks, Modern Housing",
                        "dwarka.jpg",
                        ZoneType.DELHI_CORE
                ));

                zoneRepository.save(createZone(
                        "East Delhi",
                        "Local markets, budget housing, and day-to-day Delhi life.",
                        "Local & Busy",
                        "Great for affordability and access. Not flashy, but practical.",
                        "Budget living, local markets",
                        "Students, budget movers, families",
                        "Metro access is good. Roads are crowded in peak hours.",
                        "Affordable compared to South/Central Delhi.",
                        "Markets, Temples, Street Food, Culture, Shopping",
                        "east-delhi.jpg",
                        ZoneType.DELHI_CORE
                ));

                zoneRepository.save(createZone(
                        "West Delhi",
                        "Dense residential blocks, malls, and a strong local food scene.",
                        "Fast-Moving & Local",
                        "West Delhi is lively, crowded, and very real. Good if you want energy and affordability.",
                        "Crowded, lively, affordable",
                        "Families, budget professionals, students",
                        "Metro helps a lot. Peak hours are heavy.",
                        "Generally affordable, with pockets of mid-range rent.",
                        "Shopping, Markets, Dining, Transport Hub, Local Life",
                        "west-delhi.jpg",
                        ZoneType.DELHI_CORE
                ));

                // --- NCR COMMUTER BELT ---
                zoneRepository.save(createZone(
                        "Noida",
                        "Planned NCR city with tech parks, malls, and wide roads.",
                        "Planned & Corporate",
                        "Ideal if your job is in Noida. It feels structured and new compared to Delhi.",
                        "Jobs, malls, order",
                        "IT professionals, freshers, corporate teams",
                        "Metro lines connect, but commute to central Delhi is longer.",
                        "Mid rents, better value than South Delhi.",
                        "Tech Hub, Shopping, Dining, Entertainment, Parks",
                        "noida.jpg",
                        ZoneType.NCR_COMMUTER
                ));

                zoneRepository.save(createZone(
                        "Greater Noida",
                        "Expansive NCR zone with colleges, new housing, and space.",
                        "Affordable & Spacious",
                        "Best for budget and space. Commute is long, but rent is low.",
                        "Space, college life, cheaper rent",
                        "Students, early-career, budget renters",
                        "Long metro or cab commute to Delhi core.",
                        "Lower rents and bigger homes.",
                        "Sports, Parks, Family Zones, Shopping, Residential",
                        "greater-noida.jpg",
                        ZoneType.NCR_COMMUTER
                ));

                zoneRepository.save(createZone(
                        "Ghaziabad",
                        "Dense residential NCR zone with markets and local economy.",
                        "Dense & Practical",
                        "Close to East Delhi with cheaper living costs. Busy, but convenient.",
                        "Affordable and close to East Delhi",
                        "Families, budget commuters",
                        "Metro and road access are decent but traffic can be slow.",
                        "Low to mid rents; good for families.",
                        "Temples, Electronics Markets, Bazaars, History, Culture",
                        "ghaziabad.jpg",
                        ZoneType.NCR_COMMUTER
                ));

                zoneRepository.save(createZone(
                        "Faridabad",
                        "Industrial NCR hub with parks, housing colonies, and metro access.",
                        "Industrial & Growing",
                        "A quieter NCR choice with space and steady metro connectivity.",
                        "Affordable with metro access",
                        "Professionals, families, budget movers",
                        "Commute to Delhi core is doable but long in peak hours.",
                        "Affordable rents and larger homes.",
                        "Parks, Lakes, Temples, Sports, Weekend Getaway",
                        "faridabad.jpg",
                        ZoneType.NCR_COMMUTER
                ));

                zoneRepository.save(createZone(
                        "Gurgaon",
                        "Corporate and nightlife hub with modern housing and global offices.",
                        "Fast & Global",
                        "If your office is here, life is easy. Otherwise, traffic can drain you.",
                        "Corporate hub with nightlife",
                        "Corporate professionals, expats, high earners",
                        "Commute to Delhi is possible but time-heavy in peak hours.",
                        "Higher rents; premium housing dominates.",
                        "Luxury Shopping, Fine Dining, Corporate Culture, Nightlife",
                        "gurgaon.jpg",
                        ZoneType.NCR_COMMUTER
                ));
            }
        };
    }

    private Zone createZone(String name,
                            String description,
                            String vibe,
                            String whyVisit,
                            String tagline,
                            String bestFor,
                            String commuteReality,
                            String affordabilityNotes,
                            String highlights,
                            String image,
                            ZoneType zoneType) {
        Zone zone = new Zone(name, description, image);
        zone.setVibe(vibe);
        zone.setWhyVisit(whyVisit);
        zone.setTagline(tagline);
        zone.setBestFor(bestFor);
        zone.setCommuteReality(commuteReality);
        zone.setAffordabilityNotes(affordabilityNotes);
        zone.setHighlights(highlights);
        zone.setZoneType(zoneType);
        return zone;
    }
}
