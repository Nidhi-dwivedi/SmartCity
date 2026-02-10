-- ============================================
-- USERS DATA
-- ============================================
INSERT INTO users (username, password, role) VALUES 
('testuser', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcg7b3XeKeUxWDeWjnzsQo1aZm2', 'USER'),
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcg7b3XeKeUxWDeWjnzsQo1aZm2', 'ADMIN'),
('delhi_explorer', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcg7b3XeKeUxWDeWjnzsQo1aZm2', 'USER');

-- ============================================
-- ZONES DATA (Delhi + NCR)
-- ============================================
INSERT INTO zones
(name, description, vibe, why_visit, highlights, image, tagline, best_for, commute_reality, affordability_notes, zone_type)
VALUES

('New Delhi',
'The heart of Delhi featuring government buildings, monuments, and cultural landmarks.',
'Heritage & Governance',
'Experience the political and historical center of India. From India Gate to Rashtrapati Bhavan, New Delhi showcases iconic architecture and important monuments.',
'Culture, Heritage, Monuments, Shopping, Dining',
'new-delhi.jpeg',
'History, power, and open boulevards.',
'Students, first-job professionals, history lovers',
'Metro access is solid, but traffic around central monuments is slow after 6 PM.',
'Mostly premium, but budget pockets exist around Connaught Place.',
'DELHI_CORE'),

('Old Delhi',
'Historic walled city with narrow lanes, traditional bazaars, and centuries-old mosques.',
'Chaotic & Authentic',
'Dive into the chaos and charm of Old Delhi. Jama Masjid, Red Fort, and Chandni Chowk are legendary for street food and heritage.',
'Street Food, Bazaars, Culture, History, Photography',
'old-delhi.jpeg',
'Food, heritage, and chaos in the best way.',
'Foodies, photographers, weekend explorers',
'Tight lanes, crowded rickshaws, and slow traffic. Metro helps a lot.',
'Very affordable for eats and shopping, but living can be cramped.',
'DELHI_CORE'),

('South Delhi',
'Upscale residential and commercial hub with trendy restaurants, malls, and green spaces.',
'Modern & Sophisticated',
'Discover Delhi''s trendiest neighborhoods. South Delhi features dining, boutique shopping, art galleries, and leafy neighborhoods.',
'Nightlife, Dining, Shopping, Art, Parks',
'south-delhi.jpeg',
'Cafe culture and lifestyle zones.',
'Professionals, creatives, students with mid budgets',
'Great metro coverage, but ride-hailing is still common late night.',
'Mid to premium. Some student pockets around Satya Niketan.',
'DELHI_CORE'),

('Dwarka',
'Modern suburban area with religious significance, shopping centers, and residential development.',
'Spiritual & Urban',
'Visit Dwarkadhish Temple and experience modern Delhi infrastructure. Family-friendly and spacious compared to central zones.',
'Temples, Shopping, Family, Parks, Modern Architecture',
'dwarka.jpeg',
'Spacious living with a calmer pace.',
'Families, students in west Delhi colleges',
'Blue Line metro is your lifeline. Expect longer ride times to central Delhi.',
'More affordable rentals with bigger homes.',
'DELHI_CORE'),

('East Delhi',
'Vibrant eastern area with markets, temples, and local culture. Home to Laxmi Nagar and Preet Vihar.',
'Local & Cultural',
'Experience authentic Delhi lifestyle away from tourist crowds. East Delhi offers bazaars, street food, temples, and genuine local experiences.',
'Markets, Temples, Street Food, Culture, Shopping',
'east-delhi.jpeg',
'Local life, strong markets, easy spending.',
'Students, budget seekers, local shoppers',
'Good metro coverage but traffic on bridges can be heavy.',
'Budget-friendly with lots of mid-range housing.',
'DELHI_CORE'),

('West Delhi',
'Developing area with industrial zones, shopping malls, and residential complexes.',
'Urban & Accessible',
'Explore Delhi''s growing west side with modern facilities, malls, and transport hubs.',
'Shopping, Markets, Dining, Transport Hub, Local Life',
'west-delhi.jpeg',
'Balanced for daily life and access.',
'Families, mid-budget professionals',
'Metro lines connect well, but last-mile autos are essential.',
'Mid-range with plenty of rental options.',
'DELHI_CORE'),

('Noida',
'Tech hub and satellite city with malls, restaurants, and entertainment venues.',
'Contemporary & Cosmopolitan',
'Experience Delhi''s modern face in Noida. Home to tech parks, mega malls, and diverse cuisine.',
'Tech Hub, Shopping, Dining, Entertainment, Parks',
'noida.jpeg',
'Planned living with job hubs nearby.',
'IT professionals, students with campus access',
'Metro connects well, but peak-hour crowding is real.',
'Mid-range to premium. Sector choice matters.',
'NCR_COMMUTER'),

('Greater Noida',
'Industrial and residential growth center with upcoming entertainment and sports facilities.',
'Emerging & Spacious',
'Discover Greater Noida''s spacious layouts and emerging entertainment options.',
'Sports, Parks, Family Zones, Shopping, Residential',
'greater-noida.jpeg',
'Space and affordability over city buzz.',
'College students, families, long-term renters',
'Commute is longer; plan workdays around metro time.',
'Affordable with larger flats for the price.',
'NCR_COMMUTER'),

('Ghaziabad',
'Historic city near Delhi with temples, electronics markets, and local bazaars.',
'Historic & Commercial',
'Visit Ghaziabad for temples, markets, and budget-friendly living with daily Delhi access.',
'Temples, Electronics Markets, Bazaars, History, Culture',
'ghaziabad.jpeg',
'Dense, practical, budget-first.',
'Daily commuters, families',
'Metro and rail help, but last-mile traffic is heavy.',
'Affordable for renters and shoppers.',
'NCR_COMMUTER'),

('Faridabad',
'Industrial city with parks, sports facilities, and religious sites.',
'Industrial & Recreational',
'Experience Faridabad''s quieter charm with parks and lakes. Good for weekend breaks from Delhi.',
'Parks, Lakes, Temples, Sports, Weekend Getaway',
'faridabad.jpeg',
'Quieter, greener, more residential.',
'Families, long-term renters',
'Violet line helps, but commute to central Delhi is longer.',
'Generally affordable with larger homes.',
'NCR_COMMUTER'),

('Gurgaon',
'Financial district and luxury shopping destination with world-class restaurants and hotels.',
'Upscale & Global',
'Delhi''s premium addresses for shopping, dining, and corporate culture.',
'Luxury Shopping, Fine Dining, Corporate Culture, Nightlife',
'gurgaon.jpeg',
'Corporate and premium lifestyle zone.',
'Corporate professionals, higher budgets',
'Metro is improving, but last-mile cabs are common.',
'Premium overall, with a few mid-range pockets.',
'NCR_COMMUTER');

-- ============================================
-- HOTELS DATA
-- ============================================
INSERT INTO hotels (name, description, rating, zone_id, latitude, longitude, price_range, top_pick, address, type) VALUES

-- New Delhi Hotels
('Taj New Delhi', 
'Historic luxury hotel overlooking Rajpath with world-class service.', 
4.8, 1, 28.6265, 77.2114, 'Luxury', true, 'Rajpath, New Delhi', 'HOTEL'),

('The Oberoi New Delhi', 
'Five-star hotel with fine dining and spa facilities in prime location.', 
4.7, 1, 28.6203, 77.2130, 'Luxury', true, 'Dr. Rajendra Prasad Road, New Delhi', 'HOTEL'),

('ITC Maurya Sheraton', 
'Luxury resort-style hotel with multiple restaurants and wellness center.', 
4.6, 1, 28.6161, 77.2156, 'Luxury', false, 'Diplomatic Enclave, New Delhi', 'HOTEL'),

('Hotel Thirty Three', 
'Boutique budget hotel with clean rooms and helpful staff.', 
3.8, 1, 28.6180, 77.2140, 'Budget', false, 'Ashoka Road, New Delhi', 'HOTEL'),

-- Old Delhi Hotels
('Metropolis Hotel', 
'Budget-friendly heritage hotel near Jama Masjid with rooftop views.', 
3.5, 2, 28.6565, 77.2300, 'Budget', true, 'Chandni Chowk, Old Delhi', 'HOTEL'),

('The Grand Deepali', 
'Mid-range hotel with traditional Mughal architecture and courtyard.', 
3.7, 2, 28.6540, 77.2310, 'Mid', false, 'Gali Nai Sarak, Old Delhi', 'HOTEL'),

-- South Delhi Hotels
('Pullman New Delhi Aerocity', 
'Modern 4-star hotel with city views and easy airport access.', 
4.4, 3, 28.5700, 77.2920, 'Premium', true, 'Aerocity, South Delhi', 'HOTEL'),

('The Leela New Delhi', 
'Upscale resort with gardens, pools, and Michelin-starred dining.', 
4.9, 3, 28.5501, 77.2536, 'Luxury', true, 'Vikas Marg, South Delhi', 'HOTEL'),

('Bloomroom Boutique Hotel', 
'Charming small hotel with personal service and artistic interiors.', 
4.1, 3, 28.5650, 77.2760, 'Mid', false, 'Hauz Khas Village, South Delhi', 'HOTEL'),

-- Dwarka Hotels
('Radisson Blu Dwarka', 
'Business 4-star hotel with modern amenities near Dwarkadhish Temple.', 
4.3, 4, 28.5900, 77.0450, 'Premium', true, 'Sector 9, Dwarka', 'HOTEL'),

('Stay Simple Dwarka', 
'Budget hotel with basic amenities for travelers.', 
3.6, 4, 28.5920, 77.0460, 'Budget', false, 'Sector 8, Dwarka', 'HOTEL'),

-- East Delhi Hotels
('The Grand Delhi', 
'Mid-range hotel in the heart of Laxmi Nagar with easy market access.', 
3.8, 5, 28.5680, 77.2960, 'Mid', false, 'Laxmi Nagar, East Delhi', 'HOTEL'),

-- West Delhi Hotels
('Hotel Rajouri Garden', 
'Budget hotel with good connectivity in West Delhi.', 
3.5, 6, 28.6500, 77.0640, 'Budget', false, 'Rajouri Garden, West Delhi', 'HOTEL'),

-- Noida Hotels
('Novotel Noida City Centre', 
'Contemporary hotel with rooftop bar and city views.', 
4.2, 7, 28.5850, 77.3680, 'Premium', true, 'Sector 62, Noida', 'HOTEL'),

('Hotel Gold Leaf', 
'Budget-friendly hotel with clean rooms and 24-hour service.', 
3.7, 7, 28.5900, 77.3650, 'Budget', false, 'Sector 18, Noida', 'HOTEL'),

-- Greater Noida Hotels
('StayOkay Greater Noida', 
'Comfortable mid-range hotel with modern facilities.', 
3.9, 8, 28.4750, 77.5340, 'Mid', true, 'Sector 1, Greater Noida', 'HOTEL'),

-- Ghaziabad Hotels
('Radisson Blu Ghaziabad', 
'Premium hotel with business facilities and good connectivity.', 
4.1, 9, 28.6692, 77.4060, 'Premium', true, 'Ghaziabad City', 'HOTEL'),

('Hotel Ghaziabad Pride', 
'Budget hotel with essential amenities.', 
3.4, 9, 28.6700, 77.4070, 'Budget', false, 'Ghaziabad', 'HOTEL'),

-- Faridabad Hotels
('Radisson Blu Faridabad', 
'Upscale hotel with wellness facilities and fine dining.', 
4.3, 10, 28.4089, 77.3178, 'Premium', true, 'Faridabad', 'HOTEL'),

-- Gurgaon Hotels
('JW Marriott Gurgaon', 
'Luxury 5-star property with multiple outlets and wellness facilities.', 
4.8, 11, 28.4595, 77.0589, 'Luxury', true, 'MG Road, Gurgaon', 'HOTEL'),

('Leela Gurgaon', 
'Ultra-luxury resort with spa, fine dining, and premium service.', 
4.9, 11, 28.4435, 77.0845, 'Luxury', true, 'Golf Course Road, Gurgaon', 'HOTEL');

-- ============================================
-- ATTRACTIONS DATA
-- ============================================
INSERT INTO attractions (name, description, rating, zone_id, latitude, longitude, price_range, top_pick, type) VALUES

-- New Delhi Attractions
('India Gate', 
'Iconic war memorial and popular meeting point surrounded by lawns. Perfect for evening walks and photography.', 
4.7, 1, 28.6129, 77.2295, 'Free', true, 'ATTRACTION'),

('Rashtrapati Bhavan', 
'Official residence of Indian President with stunning architecture and heritage gardens. Guided tours available.', 
4.5, 1, 28.6189, 77.1996, 'Budget', true, 'ATTRACTION'),

('National Museum', 
'Houses extensive collection of Indian art, sculptures, and historical artifacts spanning centuries.', 
4.3, 1, 28.6177, 77.2224, 'Budget', false, 'ATTRACTION'),

('Lodhi Gardens', 
'15th-century garden complex with tombs and scenic walking paths. Ideal for morning jogs and peaceful strolls.', 
4.6, 1, 28.5933, 77.2187, 'Free', true, 'ATTRACTION'),

-- Old Delhi Attractions
('Red Fort (Lal Qila)', 
'UNESCO World Heritage Site with stunning Mughal architecture. Explore palace complexes and museums inside.', 
4.6, 2, 28.6562, 77.2410, 'Budget', true, 'ATTRACTION'),

('Jama Masjid', 
'India''s largest mosque built by Mughal Emperor Shah Jahan. Climb minarets for panoramic Old Delhi views.', 
4.5, 2, 28.6565, 77.2309, 'Budget', true, 'ATTRACTION'),

('Chandni Chowk Street Market', 
'Historic market street famous for textiles, jewelry, and sweets. Navigate narrow lanes and haggle for deals.', 
4.4, 2, 28.6510, 77.2305, 'Budget', true, 'ATTRACTION'),

-- South Delhi Attractions
('Hauz Khas Village', 
'Hip neighborhood with lake views, art galleries, boutiques, and rooftop bars. Perfect day-night destination.', 
4.5, 3, 28.5555, 77.2700, 'Free', true, 'ATTRACTION'),

('Mehrauli Archeological Park', 
'Ancient monuments and ruins scattered across 80 acres. Early Islamic architecture and green spaces.', 
4.2, 3, 28.5240, 77.2639, 'Budget', false, 'ATTRACTION'),

('Garden of Five Senses', 
'Modern theme park with sculptures, rides, and interactive zones. Great for families and photographers.', 
4.1, 3, 28.5210, 77.2790, 'Mid', false, 'ATTRACTION'),

-- Dwarka Attractions
('Dwarkadhish Temple', 
'Ancient temple dedicated to Krishna with intricate carvings and spiritual atmosphere. Daily devotions and aarti.', 
4.4, 4, 28.5867, 77.0445, 'Free', true, 'ATTRACTION'),

('Dwarka Metro Station', 
'Modern transportation hub with shopping complex and food court.', 
3.9, 4, 28.5885, 77.0455, 'Free', false, 'ATTRACTION'),

-- East Delhi Attractions
('Raj Ghat', 
'Holy temple dedicated to Goddess Kali with spiritual atmosphere and local devotion.', 
4.3, 5, 28.5700, 77.3050, 'Free', true, 'ATTRACTION'),

('Laxmi Nagar Market', 
'Traditional market with local vendors, affordable shopping, and street food.', 
4.0, 5, 28.5680, 77.2960, 'Free', false, 'ATTRACTION'),

-- West Delhi Attractions
('Rajouri Garden Market', 
'Bustling market with clothing, electronics, and street food options.', 
3.8, 6, 28.6500, 77.0640, 'Free', false, 'ATTRACTION'),

-- Noida Attractions
('Phoenix Market City', 
'Modern shopping mall with 300+ brands, dining, and entertainment options.', 
4.3, 7, 28.5850, 77.3680, 'Free', true, 'ATTRACTION'),

('DLF Mall of India', 
'Massive shopping and entertainment complex with multiplexes and restaurants.', 
4.2, 7, 28.5900, 77.3650, 'Free', true, 'ATTRACTION'),

-- Greater Noida Attractions
('Sports City Complex', 
'Multi-sport complex for cricket, badminton, swimming, and fitness.', 
4.1, 8, 28.4750, 77.5340, 'Mid', true, 'ATTRACTION'),

-- Ghaziabad Attractions
('Raj Ghat Temple', 
'Historic temple with ancient architecture and spiritual significance.', 
4.2, 9, 28.6692, 77.4060, 'Free', true, 'ATTRACTION'),

('Ghaziabad Electronics Market', 
'Famous market for electronics, gadgets, and tech accessories with competitive prices.', 
4.0, 9, 28.6700, 77.4070, 'Free', false, 'ATTRACTION'),

-- Faridabad Attractions
('Surajkund Lake', 
'Scenic artificial lake with walking trails, picnic spots, and seasonal water sports.', 
4.1, 10, 28.4089, 77.3178, 'Free', true, 'ATTRACTION'),

('Badkhal Lake', 
'Historical reservoir with nature trails and recreational activities.', 
3.9, 10, 28.3850, 77.3550, 'Free', false, 'ATTRACTION'),

-- Gurgaon Attractions
('Kingdom of Dreams', 
'Entertainment complex with theatrical shows, live performances, and interactive experiences.', 
4.3, 11, 28.4529, 77.0752, 'Premium', true, 'ATTRACTION'),

('Ambience Mall & Cyber Hub', 
'Modern commercial hub with shopping, dining, and entertainment in futuristic setting.', 
4.2, 11, 28.4595, 77.0645, 'Mid', false, 'ATTRACTION'),

('MGF Metropolitan Mall', 
'Premium shopping destination with luxury brands and fine dining.', 
4.4, 11, 28.4600, 77.0700, 'Premium', true, 'ATTRACTION');

-- ============================================
-- CAFES DATA
-- ============================================
INSERT INTO cafes (name, description, rating, zone_id, latitude, longitude, price_range, top_pick, type) VALUES

-- New Delhi Cafes
('CafÃ© Turtle', 
'Cozy indie cafÃ© with organic coffee, homemade pastries, and board games. Social hub for creatives.', 
4.4, 1, 28.6145, 77.2245, 'Budget', true, 'CAFE'),

('Eatopia', 
'Healthy food cafÃ© with organic salads, smoothie bowls, and nutritious meals. Perfect for health-conscious eaters.', 
4.2, 1, 28.6180, 77.2160, 'Mid', false, 'CAFE'),

('The Big Chill CafÃ©', 
'Spacious modern cafÃ© with Italian pastas, desserts, and strong coffee culture.', 
4.3, 1, 28.6170, 77.2220, 'Mid', false, 'CAFE'),

-- Old Delhi Street Food
('Paranthewaligulli', 
'Famous paratha street with vendors cooking fresh stuffed breads. Authentic Old Delhi experience.', 
4.6, 2, 28.6480, 77.2285, 'Budget', true, 'CAFE'),

('Jalebi Chur Chur', 
'Sweet shop famous for jalebis and Indian sweets. 100+ year old establishment.', 
4.5, 2, 28.6455, 77.2310, 'Budget', true, 'CAFE'),

('Karim''s Restaurant', 
'Legendary Mughlai cuisine restaurant serving since 1913. Famous for mutton burra and nihari.', 
4.5, 2, 28.6520, 77.2340, 'Mid', true, 'CAFE'),

-- South Delhi Cafes
('Third Wave Coffee', 
'Specialty coffee roastery with single-origin beans and latte art. Minimalist, hipster vibe.', 
4.5, 3, 28.5580, 77.2705, 'Mid', true, 'CAFE'),

('The Loopholes CafÃ©', 
'Quirky indie cafÃ© with art installations, live music, and mismatched furniture.', 
4.3, 3, 28.5560, 77.2690, 'Budget', false, 'CAFE'),

('Smoke House Deli', 
'Premium deli and cafÃ© with European delights, gourmet sandwiches, and quality wines.', 
4.4, 3, 28.5560, 77.2715, 'Premium', true, 'CAFE'),

-- Dwarka Cafes
('CafÃ© Cappuccino', 
'Family-friendly cafÃ© with Indian and international menu.', 
3.9, 4, 28.5900, 77.0440, 'Budget', false, 'CAFE'),

('Chai CafÃ© Dwarka', 
'Cozy local cafÃ© serving traditional Indian chai and snacks.', 
3.7, 4, 28.5920, 77.0460, 'Budget', true, 'CAFE'),

-- East Delhi Cafes
('Local Chai Spot', 
'Authentic street chai stall with traditional Indian snacks and sweets.', 
3.8, 5, 28.5700, 77.2960, 'Budget', false, 'CAFE'),

('Laxmi Nagar Treats', 
'Popular local cafÃ© serving traditional Indian sweets and tea.', 
3.9, 5, 28.5680, 77.2980, 'Budget', true, 'CAFE'),

-- West Delhi Cafes
('West Delhi CafÃ©', 
'Local cafÃ© with traditional north Indian food and chai.', 
3.6, 6, 28.6500, 77.0640, 'Budget', false, 'CAFE'),

-- Noida Cafes
('Starbucks Noida', 
'Premium coffee chain with WiFi and business-friendly atmosphere.', 
3.8, 7, 28.5850, 77.3680, 'Mid', false, 'CAFE'),

('CafÃ© Mocha Noida', 
'Cozy local cafÃ© with great coffee, cakes, and snacks.', 
4.1, 7, 28.5870, 77.3650, 'Budget', true, 'CAFE'),

('The Coffee Bean & Tea Leaf', 
'Premium beverage outlet with premium snacks.', 
3.9, 7, 28.5840, 77.3700, 'Mid', false, 'CAFE'),

-- Greater Noida Cafes
('Greater Noida CafÃ©', 
'Modern cafÃ© with comfortable seating and good food options.', 
3.8, 8, 28.4750, 77.5340, 'Budget', true, 'CAFE'),

-- Ghaziabad Cafes
('Chai Express Ghaziabad', 
'Quick service cafÃ© with Indian street food and chai.', 
3.5, 9, 28.6692, 77.4060, 'Budget', false, 'CAFE'),

('Ghaziabad Coffee House', 
'Traditional coffee shop serving local and international beverages.', 
3.7, 9, 28.6700, 77.4070, 'Budget', true, 'CAFE'),

-- Faridabad Cafes
('Surajkund CafÃ©', 
'Lakeside cafÃ© with scenic views and light refreshments.', 
3.9, 10, 28.4089, 77.3178, 'Budget', true, 'CAFE'),

-- Gurgaon Cafes
('CafÃ© Coffee Day - Cyber Hub', 
'Modern coffee outlet in premium location with high-speed WiFi.', 
3.9, 11, 28.4592, 77.0648, 'Mid', false, 'CAFE'),

('Brew CafÃ© Gurgaon', 
'Artisanal cafÃ© with farm-to-table philosophy and specialty brews.', 
4.4, 11, 28.4580, 77.0660, 'Mid', true, 'CAFE'),

('The Artisan CafÃ©', 
'Premium cafÃ© with specialty coffee, pastries, and art displays.', 
4.3, 11, 28.4590, 77.0670, 'Premium', true, 'CAFE');


