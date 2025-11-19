-- Clear existing data from event_entity table
TRUNCATE TABLE event_entity CASCADE;

INSERT INTO public.event_entity (
    id, event_number, name, description, organizer, min_participants, max_participants, location,
    start_date, end_date, start_time, end_time, price, category, requirement,
    equipment, additional_package, additional_package_price
) VALUES
(1, 'HIK-2025-VBG-1',
 'Pfänder Mountain Summit Hike',
 'Enjoy breathtaking views of Lake Constance and the Swiss Alps from the 1064m summit of Pfänder. This guided hike takes you through beautiful alpine meadows and forest trails above Bregenz.',
 'Vorarlberg Outdoor Club',
 8, 25,
 'Pfänderbahn Talstation, Bregenz',
 '2025-06-15'::date, '2025-06-15'::date, '09:00:00'::time, '15:00:00'::time,
 35.00,
 'HIKING',
 'Basic fitness level required',
 'Hiking boots, backpack, 1.5L water, weather-appropriate clothing, sunscreen',
 'Cable car ticket included', 0.00
),
(2, 'KAY-2025-VBG-2',
 'Lake Constance Kayaking Tour',
 'Explore the beautiful shores of Lake Constance (Bodensee) by kayak. Paddle from Bregenz harbor along the Austrian coastline, with stunning views of the lake and surrounding mountains. Suitable for beginners.',
 'Bodensee Adventures',
 6, 15,
 'Bregenz Harbor, Lake Constance',
 '2025-07-20'::date, '2025-07-20'::date, '10:00:00'::time, '14:00:00'::time,
 55.00,
 'Adventure',
 'Swimming ability required, no kayaking experience necessary',
 'Swimwear, towel, sunscreen, waterproof bag for personal items',
 'Wetsuit rental', 10.00
),
(3, 'MTB-2025-VBG-3',
 'Karren Mountain Bike Trail',
 'Experience thrilling mountain biking on the Karren mountain trails above Dornbirn. This intermediate-level tour includes various trails with technical sections and panoramic views of the Rhine Valley.',
 'Dornbirn Mountain Sports',
 6, 12,
 'Karrenseilbahn Bergstation, Dornbirn',
 '2025-08-10'::date, '2025-08-10'::date, '13:00:00'::time, '17:30:00'::time,
 45.00,
 'CYCLING',
 'Intermediate mountain biking skills, own mountain bike or rental needed',
 'Mountain bike (or rent locally), helmet (mandatory), gloves, protective gear, water bottle',
 'Bike rental and cable car ticket', 25.00
),
(4, 'GOR-2025-VBG-4',
 'Rappenlochschlucht Gorge Adventure',
 'Discover one of the most impressive gorges in Central Europe! Walk through the dramatic Rappenlochschlucht and Alplochschlucht near Dornbirn, featuring wooden walkways, waterfalls, and stunning rock formations.',
 'Alpenverein Dornbirn',
 10, 30,
 'Rappenlochschlucht Entrance, Gütle, Dornbirn',
 '2025-09-05'::date, '2025-09-05'::date, '10:30:00'::time, '14:30:00'::time,
 25.00,
 'HIKING',
 'Basic fitness, not suitable for those with fear of heights',
 'Comfortable walking shoes, light jacket (gorge is cool), water bottle, camera',
 'Guided geology tour', 8.00
),
(5, 'HIK-2025-VBG-5',
 'Bregenzerwald Alpine Pasture Hike',
 'Traditional alpine experience in the beautiful Bregenzerwald region. Hike through lush meadows, visit authentic alpine huts, and taste local cheese. Discover the traditional Vorarlberg alpine farming culture.',
 'Bregenzerwald Guides',
 8, 20,
 'Andelsbuch, Bregenzerwald',
 '2025-10-01'::date, '2025-10-01'::date, '09:30:00'::time, '16:00:00'::time,
 40.00,
 'HIKING',
 'Moderate fitness level',
 'Hiking boots, weatherproof jacket, daypack, 2L water, snacks',
 'Traditional alpine lunch with local specialties', 15.00
);

-- Reset the sequence to start from 6 for future inserts
SELECT setval('event_entity_id_seq', 6, false);

