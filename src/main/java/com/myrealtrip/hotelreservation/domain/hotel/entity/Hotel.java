package com.myrealtrip.hotelreservation.domain.hotel.entity;

import com.myrealtrip.hotelreservation.config.jpa.DefaultTimeStampEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(
        name = "hotel",
        indexes = {@Index(name = "idx_hotel_name", columnList = "name")})
public class Hotel extends DefaultTimeStampEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;


    @Builder(access = AccessLevel.PRIVATE)
    public Hotel(String name) {
        this.name = name;
    }

    public static Hotel createHotel(String hotelName) {
        return Hotel.builder()
                .name(hotelName)
                .build();
    }
}
