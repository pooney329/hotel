package com.myrealtrip.hotelreservation.domain.roomtype.entity;

import com.myrealtrip.hotelreservation.config.jpa.DefaultTimeStampEntity;
import com.myrealtrip.hotelreservation.domain.hotel.entity.Hotel;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Table(
        name = "room_type",
        indexes = {
                @Index(name = "idx_room_type_hotel_id", columnList = "hotel_id")
        })
public class RoomType extends DefaultTimeStampEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "price", nullable = false)
    private long price;

    @Column(name = "capacity", nullable = false)
    private Integer capacity;
}
