-- =========================
-- HOTEL
-- =========================
INSERT INTO hotel (id, name, created_at, updated_at)
VALUES (1, 'Seoul Central Hotel', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- =========================
-- ROOM_TYPE
-- capacity: 방 1개 최대 인원
-- price: 1박 기준
-- =========================
INSERT INTO room_type (id, hotel_id, name, capacity, price, created_at, updated_at)
VALUES
    (1, 1, 'Standard Double', 2, 120000, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (2, 1, 'Deluxe Twin',     3, 160000, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (3, 1, 'Family Suite',    4, 220000, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- =========================
-- INVENTORY
-- total_count: 판매 가능한 총 객실 수
-- available_count: 남은 객실 수
-- stay_date: 숙박일(체크인 날짜부터 "박" 단위로 들어감)
-- (room_type_id, stay_date)는 유니크 권장
-- =========================

-- Standard Double (총 10, 일부 날짜 sold out 예시)
INSERT INTO inventory (room_type_id, stay_date, total_count, available_count, created_at, updated_at)
VALUES
    (1, DATE '2026-01-20', 10, 10, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (1, DATE '2026-01-21', 10,  3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (1, DATE '2026-01-22', 10,  0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP), -- 이 날짜 때문에 minAvailable=0
    (1, DATE '2026-01-23', 10,  5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (1, DATE '2026-01-24', 10,  7, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (1, DATE '2026-01-25', 10,  2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (1, DATE '2026-01-26', 10,  9, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Deluxe Twin (총 5)
INSERT INTO inventory (room_type_id, stay_date, total_count, available_count, created_at, updated_at)
VALUES
    (2, DATE '2026-01-20', 5, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (2, DATE '2026-01-21', 5, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (2, DATE '2026-01-22', 5, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (2, DATE '2026-01-23', 5, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (2, DATE '2026-01-24', 5, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (2, DATE '2026-01-25', 5, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (2, DATE '2026-01-26', 5, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Family Suite (총 2)
INSERT INTO inventory (room_type_id, stay_date, total_count, available_count, created_at, updated_at)
VALUES
    (3, DATE '2026-01-20', 2, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (3, DATE '2026-01-21', 2, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (3, DATE '2026-01-22', 2, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (3, DATE '2026-01-23', 2, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (3, DATE '2026-01-24', 2, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (3, DATE '2026-01-25', 2, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (3, DATE '2026-01-26', 2, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
