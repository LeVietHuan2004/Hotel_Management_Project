-- ===============================
-- ROOM TYPES
-- ===============================
INSERT IGNORE INTO room_types (id, name, description, base_price, max_occupancy, bed_type)
VALUES
(1, 'Standard', 'Standard room - customized', 55.00, 2, 'Queen'),
(2, 'Deluxe', 'Deluxe room - customized', 90.00, 3, 'King'),
(3, 'Suite', 'Suite - customized', 170.00, 4, 'King');

-- ===============================
-- ROOMS
-- ===============================
INSERT IGNORE INTO rooms (id, room_number, floor, status, view_type, is_smoking, room_type_id)
VALUES
(1, 'A101', 1, 'AVAILABLE', 'City', false, 1),
(2, 'A102', 1, 'OCCUPIED', 'City', false, 1),
(3, 'B201', 2, 'AVAILABLE', 'Sea', false, 2),
(4, 'B202', 2, 'CLEANING', 'Sea', false, 2),
(5, 'C301', 3, 'RESERVED', 'Garden', true, 3),
(6, 'C302', 3, 'AVAILABLE', 'Garden', false, 3),
(7, 'D401', 4, 'AVAILABLE', 'City', false, 2);

-- ===============================
-- FACILITIES
-- ===============================
INSERT IGNORE INTO facilities (id, name, description)
VALUES
(1, 'Wifi', 'Free high-speed internet'),
(2, 'Mini Bar', 'Mini bar in room'),
(3, 'Air Conditioner', 'Air conditioning'),
(4, 'TV', 'Smart TV'),
(5, 'Balcony', 'Private balcony');

-- ===============================
-- ROOM_FACILITIES
-- ===============================
INSERT IGNORE INTO room_facilities (room_id, facility_id)
VALUES
(1, 1), (1, 3), (1, 4),
(2, 1), (2, 3),
(3, 1), (3, 4), (3, 5),
(4, 1), (4, 3),
(5, 1), (5, 2), (5, 4),
(6, 1), (6, 3), (6, 4), (6, 5),
(7, 1), (7, 3), (7, 4);
