------------------------------------------------------------
-- 1) HOTEL
------------------------------------------------------------
CREATE TABLE hotel
(
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    name       VARCHAR(100) NOT NULL,
    created_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_hotel_name ON hotel (name);

------------------------------------------------------------
-- 2) ROOM_TYPE
------------------------------------------------------------
CREATE TABLE room_type
(
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    hotel_id   BIGINT       NOT NULL,
    name       VARCHAR(100) NOT NULL,
    capacity   INT          NOT NULL,
    price      BIGINT       NOT NULL, -- per night
    created_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_room_type_hotel
        FOREIGN KEY (hotel_id) REFERENCES hotel (id),

    CONSTRAINT ck_room_type_capacity
        CHECK (capacity > 0),

    CONSTRAINT ck_room_type_price
        CHECK (price >= 0)
);

CREATE INDEX idx_room_type_hotel_id ON room_type (hotel_id);

------------------------------------------------------------
-- 3) INVENTORY (RoomAvailability)
------------------------------------------------------------
CREATE TABLE inventory
(
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    room_type_id    BIGINT    NOT NULL,
    stay_date       DATE      NOT NULL,
    total_count     INT       NOT NULL,
    available_count INT       NOT NULL,
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_inventory_room_type
        FOREIGN KEY (room_type_id) REFERENCES room_type (id),

    CONSTRAINT uq_inventory_room_type_date
        UNIQUE (room_type_id, stay_date),

    CONSTRAINT ck_inventory_non_negative
        CHECK (
                    total_count >= 0 AND
                    available_count >= 0 AND
                    available_count <= total_count
            )
);

CREATE INDEX idx_inventory_room_type_date ON inventory (room_type_id, stay_date);

------------------------------------------------------------
-- 4) RESERVATION
------------------------------------------------------------
CREATE TABLE reservation
(
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    room_type_id BIGINT      NOT NULL,

    guest_name   VARCHAR(80) NOT NULL,

    check_in     DATE        NOT NULL,
    check_out    DATE        NOT NULL,

    room_count   INT         NOT NULL,

    total_price  INT         NOT NULL,

    status       VARCHAR(20) NOT NULL,
    canceled_at  TIMESTAMP NULL,

    created_at   TIMESTAMP   NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at   TIMESTAMP   NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_reservation_room_type
        FOREIGN KEY (room_type_id) REFERENCES room_type (id),

    CONSTRAINT ck_reservation_date_range
        CHECK (check_in < check_out),

    CONSTRAINT ck_reservation_rooms
        CHECK (room_count > 0),

    CONSTRAINT ck_reservation_status
        CHECK (status IN ('CONFIRMED', 'CANCELED'))
);

CREATE INDEX idx_reservation_room_type_id ON reservation (room_type_id);
CREATE INDEX idx_reservation_status ON reservation (status);
CREATE INDEX idx_reservation_check_in_out ON reservation (check_in, check_out);
