package com.myrealtrip.hotelreservation.domain.inventory.repository.query.dao;

import com.querydsl.core.annotations.QueryProjection;

public record RoomTypeInventoryDao(
        Long roomTypeId,
        String roomTypeName,
        int minAvailableCount,
        long price
) {

    @QueryProjection
    public RoomTypeInventoryDao {
    }
}
