TRUNCATE TABLE event_category, event, users, additional_package, customer, booking, participant RESTART IDENTITY CASCADE;

-- ==========================================
-- SEED EVENT CATEGORIES
-- ==========================================
INSERT INTO public.event_category (id, name, description)
VALUES (1, 'Hiking', 'Walking and trekking activities in nature'),
       (2, 'Mountain Biking', 'Cycling adventures on mountain trails'),
       (3, 'Water Sports', 'Activities on lakes and rivers including kayaking and paddleboarding'),
       (4, 'Rock Climbing', 'Indoor and outdoor climbing experiences'),
       (5, 'Winter Sports', 'Skiing, snowboarding, and winter activities'),
       (6, 'Trail Running', 'Running adventures on mountain and forest trails'),
       (7, 'Camping', 'Overnight outdoor experiences and wilderness camping'),
       (8, 'Wildlife Watching', 'Nature observation and wildlife photography'),
       (9, 'Yoga & Wellness', 'Outdoor yoga, meditation, and wellness activities'),
       (10, 'Team Building', 'Group activities and outdoor team challenges');

-- Manually advance the sequence for event_category to prevent duplicate key errors
SELECT setval('event_category_id_seq', (SELECT MAX(id) FROM event_category), true);

-- ==========================================
-- SEED EVENTS
-- ==========================================
INSERT INTO public.event (id, event_number, name, description, organizer, min_participants, max_participants,
                                 location, start_date, end_date, start_time, end_time, price, category_id, requirement,
                                 equipment)
VALUES (1, 'HIK-2025-VBG-1',
        'Pfänder Mountain Summit Hike',
        'Enjoy breathtaking views of Lake Constance and the Swiss Alps from the 1064m summit of Pfänder. This guided hike takes you through beautiful alpine meadows and forest trails above Bregenz.',
        'Vorarlberg Outdoor Club',
        8, 25,
        'Pfänderbahn Talstation, Bregenz',
        '2025-06-15'::date, '2025-06-15'::date, '09:00:00'::time, '15:00:00'::time,
        35.00, 1,
        'Basic fitness level required',
        'Hiking boots, backpack, 1.5L water, weather-appropriate clothing, sunscreen'),
       (2, 'KAY-2025-VBG-2',
        'Lake Constance Kayaking Tour',
        'Explore the beautiful shores of Lake Constance (Bodensee) by kayak. Paddle from Bregenz harbor along the Austrian coastline, with stunning views of the lake and surrounding mountains. Suitable for beginners.',
        'Bodensee Adventures',
        6, 15,
        'Bregenz Harbor, Lake Constance',
        '2025-07-20'::date, '2025-07-20'::date, '10:00:00'::time, '14:00:00'::time,
        55.00, 3,
        'Swimming ability required, no kayaking experience necessary',
        'Swimwear, towel, sunscreen, waterproof bag for personal items'),
       (3, 'MTB-2025-VBG-3',
        'Karren Mountain Bike Trail',
        'Experience thrilling mountain biking on the Karren mountain trails above Dornbirn. This intermediate-level tour includes various trails with technical sections and panoramic views of the Rhine Valley.',
        'Dornbirn Mountain Sports',
        6, 12,
        'Karrenseilbahn Bergstation, Dornbirn',
        '2025-08-10'::date, '2025-08-10'::date, '13:00:00'::time, '17:30:00'::time,
        45.00, 2,
        'Intermediate mountain biking skills, own mountain bike or rental needed',
        'Mountain bike (or rent locally), helmet (mandatory), gloves, protective gear, water bottle'),
       (4, 'GOR-2025-VBG-4',
        'Rappenlochschlucht Gorge Adventure',
        'Discover one of the most impressive gorges in Central Europe! Walk through the dramatic Rappenlochschlucht and Alplochschlucht near Dornbirn, featuring wooden walkways, waterfalls, and stunning rock formations.',
        'Alpenverein Dornbirn',
        10, 30,
        'Rappenlochschlucht Entrance, Gütle, Dornbirn',
        '2025-09-05'::date, '2025-09-05'::date, '10:30:00'::time, '14:30:00'::time,
        25.00, 1,
        'Basic fitness, not suitable for those with fear of heights',
        'Comfortable walking shoes, light jacket (gorge is cool), water bottle, camera'),
       (5, 'HIK-2025-VBG-5',
        'Bregenzerwald Alpine Pasture Hike',
        'Traditional alpine experience in the beautiful Bregenzerwald region. Hike through lush meadows, visit authentic alpine huts, and taste local cheese. Discover the traditional Vorarlberg alpine farming culture.',
        'Bregenzerwald Guides',
        8, 20,
        'Andelsbuch, Bregenzerwald',
        '2025-10-01'::date, '2025-10-01'::date, '09:30:00'::time, '16:00:00'::time,
        40.00, 1,
        'Moderate fitness level',
        'Hiking boots, weatherproof jacket, daypack, 2L water, snacks'),
       (6, 'HIK-2025-VBG-6',
        'Golm Mountain Ridge Panorama Hike',
        'Experience spectacular alpine panoramas on this ridge hike at Golm mountain (2124m). Traverse high-altitude trails with breathtaking views of the Rätikon mountain range and Montafon valley.',
        'Montafon Alpine Guides',
        6, 18,
        'Golmerbahn Talstation, Tschagguns',
        '2025-06-22'::date, '2025-06-22'::date, '09:00:00'::time, '16:00:00'::time,
        48.00, 1,
        'Good fitness level required, sure-footedness',
        'Mountain hiking boots, trekking poles, windproof jacket, sunglasses, 2L water, energy snacks'),
       (7, 'HIK-2025-VBG-7',
        'Nenzinger Himmel',
        'Discover the legendary Nenzinger Himmel, a pristine alpine valley surrounded by majestic peaks. This challenging full-day hike features untouched nature, crystal-clear mountain streams, and stunning rock formations.',
        'Bergwelt Vorarlberg',
        8, 20,
        'Nenzinger Himmel Parkplatz, Nenzing',
        '2025-07-12'::date, '2025-07-12'::date, '08:30:00'::time, '17:00:00'::time,
        42.00, 1,
        'Very good fitness required, 900m elevation gain',
        'Sturdy hiking boots, weatherproof clothing, backpack, 2.5L water, packed lunch, first aid kit'),
       (8, 'HIK-2025-VBG-8',
        'Lünersee Alpine Lake Circuit',
        'Hike around the stunning turquoise Lünersee (1970m), one of the most beautiful alpine lakes in the Alps. Enjoy mountain reflections, alpine meadows, and opportunities to spot marmots.',
        'Brandnertal Adventures',
        10, 25,
        'Lünerseebahn Talstation, Brand',
        '2025-08-05'::date, '2025-08-05'::date, '10:00:00'::time, '15:30:00'::time,
        38.00, 1,
        'Moderate fitness level, family-friendly',
        'Comfortable hiking shoes, sun protection, camera, water bottle, light jacket'),
       (9, 'VIA-2025-VBG-9',
        'Bürs Canyon',
        'Thrilling via ferrata experience in the spectacular gorge near Bludenz. Navigate iron ladders, cables, and suspension bridges through dramatic rock faces. Perfect for adventurers seeking an adrenaline rush in a safe environment.',
        'Alpenkletterschule Vorarlberg',
        4, 10,
        'Kletterzentrum Bludenz, Bludenz',
        '2025-07-28'::date, '2025-07-28'::date, '14:00:00'::time, '18:00:00'::time,
        65.00, 4,
        'Head for heights essential, minimum age 14, no climbing experience required',
        'Sportswear, sturdy shoes, gloves recommended, water bottle'),
       (10, 'HIK-2025-VBG-10',
        'Feldkirch Historic Town and Castle Hike',
        'Combine culture and nature on this unique tour through medieval Feldkirch. Walk through the charming old town, climb up to Schattenburg Castle, and continue on scenic trails overlooking the Rhine valley with views towards Liechtenstein.',
        'Feldkirch Kulturwege',
        8, 25,
        'Marktgasse, Feldkirch Altstadt',
        '2025-09-14'::date, '2025-09-14'::date, '10:00:00'::time, '15:00:00'::time,
        32.00, 1,
        'Light fitness required, suitable for history enthusiasts',
        'Comfortable walking shoes, camera, water bottle, weather-appropriate clothing');

-- Manually advance the sequence for event to prevent duplicate key errors
SELECT setval('event_id_seq', (SELECT MAX(id) FROM event), true);

-- ==========================================
-- SEED USERS
-- ==========================================
INSERT INTO public.users (id, email, first_name, last_name, password, role, username)
VALUES (1, 'backoffice@ventry.at', 'back', 'office',
        '$2a$10$RA9fbcrlX9Oaqco/2wpcR.dinIk240THu4XXhLsfUA6SR5VuFr5Cy', 'ROLE_BACKOFFICE', 'backoffice'),
       (2, 'frontoffice@ventry.at', 'front', 'office',
        '$2a$10$MNUSxTBxdQE6qTQGdif9CuqRvTSuKehxGIsefh0BCBO3eMFKRKezC', 'ROLE_FRONTOFFICE', 'frontoffice'),
       (3, 'user@ventry.at', 'user', 'user', '$2a$10$pJMscUcVXzw59qTI7Y15DO3kDehs60eGYZufhDhbKZK6M0qQrb.J.',
        'ROLE_USER', 'user'),
       (4, 'admin@ventry.at', 'admin', 'admin',
        '$2a$10$shO60XheWwiGZGArH65VEOwu/3cw3Gebb3GvR.MUTItatUGFr4Any', 'ROLE_ADMINISTRATOR', 'admin');

-- Manually advance the sequence for user to prevent duplicate key errors
SELECT setval('users_id_seq', (SELECT MAX(id) FROM users), true);

-- ==========================================
-- SEED ADDITIONAL PACKAGES
-- ==========================================
INSERT INTO public.additional_package (id, name, description, price)
VALUES (1, 'Shuttle bus', 'A convenient shuttle service to and from the event location.', 385.00),
       (2, 'Hiking Poles', 'A pair of high-quality hiking poles to assist you on your hike.', 5.00),
       (3, 'Souvenir Photo', 'A professional photo of you at the summit.', 10.00);

-- Manually advance the sequence for additional_package to prevent duplicate key errors
SELECT setval('additional_package_id_seq', (SELECT MAX(id) FROM additional_package), true);

-- ==========================================
-- SEED EVENT ADDITIONAL PACKAGES
-- ==========================================

-- This is a join table, so it doesn't have its own sequence.
-- It's truncated by the CASCADE on event.
INSERT INTO public.event_additional_package (event_id, additional_package_id)
VALUES (1, 1),
       (1, 2),
       (1, 3);

-- ==========================================
-- SEED CUSTOMERS
-- ==========================================
INSERT INTO public.customer (id, first_name, last_name, email, phone, address, city, state, zip, country,
                                    user_id)
VALUES (1, 'Front', 'Office', 'frontoffice@ventry.at', '+436601234567', 'Hauptstraße 1', 'Bregenz', 'Vorarlberg',
        '6900', 'Austria', 2),
       (2, 'Regular', 'User', 'user@ventry.at', '+436769876543', 'Dorfplatz 5', 'Dornbirn', 'Vorarlberg', '6850',
        'Austria', 3),
       (3, 'Adventure', 'Seeker', 'adventurer@mail.com', '+4915111223344', 'Bergweg 10', 'Lindau', 'Bavaria', '88131',
        'Germany', NULL),
       (4, 'Happy', 'Hiker', 'happyhiker@mail.com', '+41795556677', 'Seestrasse 22', 'St. Gallen', 'St. Gallen', '9000',
        'Switzerland', NULL);

-- Reset the sequence for future inserts
SELECT setval('customer_id_seq', (SELECT MAX(id) FROM customer), true);

-- ==========================================
-- SEED BOOKINGS
-- ==========================================
INSERT INTO public.booking (id, event_id, customer_id, booking_date, payment_method, booking_price)
VALUES (1, 1, 1, '2025-05-20 10:00:00'::timestamp, 'Credit Card', 35.00),
       (2, 2, 2, '2025-06-01 14:30:00'::timestamp, 'PayPal', 55.00),
       (3, 3, 3, '2025-07-15 09:00:00'::timestamp, 'Invoice', 45.00),
       (4, 4, 4, '2025-08-01 11:45:00'::timestamp, 'Credit Card', 25.00),
       (5, 5, 1, '2025-08-25 16:20:00'::timestamp, 'PayPal', 40.00),
       (6, 6, 2, '2025-05-10 08:00:00'::timestamp, 'Invoice', 48.00),
       (7, 8, 3, '2025-07-01 12:00:00'::timestamp, 'Credit Card', 38.00),
       (8, 9, 4, '2025-07-10 17:00:00'::timestamp, 'PayPal', 65.00);

-- Reset the sequence for future inserts
SELECT setval('booking_id_seq', (SELECT MAX(id) FROM booking), true);

-- ==========================================
-- SEED PARTICIPANTS
-- ==========================================
INSERT INTO public.participant (id, first_name, last_name, email, phone)
VALUES (1, 'John', 'Doe', 'john.doe@mail.com', '+11234567890'),
       (2, 'Jane', 'Doe', 'jane.doe@mail.com', '+11234567891'),
       (3, 'Peter', 'Jones', 'peter.jones@mail.com', '+442079460000'),
       (4, 'Mary', 'Smith', 'mary.smith@mail.com', '+442079460001'),
       (5, 'Paul', 'Williams', 'paul.williams@mail.com', '+61298765432'),
       (6, 'Susan', 'Brown', 'susan.brown@mail.com', '+61298765433');

-- Reset the sequence for future inserts
SELECT setval('participant_id_seq', (SELECT MAX(id) FROM participant), true);
