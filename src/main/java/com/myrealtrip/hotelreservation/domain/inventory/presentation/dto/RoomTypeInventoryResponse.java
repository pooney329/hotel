package com.myrealtrip.hotelreservation.domain.inventory.presentation.dto;

import com.myrealtrip.hotelreservation.domain.inventory.application.dto.RoomTypeInventoryDto;

public record RoomTypeInventoryResponse(
        Long roomTypeId,       // 룸타입 고유 ID
        String roomTypeName,   // 룸타입 명칭 (예: 디럭스 더블)
        long minPrice,            // 박당 가격
        Integer minAvailableCount
) {

    public static RoomTypeInventoryResponse from(RoomTypeInventoryDto dto) {
        return new RoomTypeInventoryResponse(
                dto.roomTypeId(),
                dto.roomTypeName(),
                dto.price(),
                dto.minAvailableCount()
        );
    }
}
