package com.myrealtrip.hotelreservation.domain.inventory.application.dto;

import com.myrealtrip.hotelreservation.domain.inventory.repository.query.dao.RoomTypeInventoryDao;

public record RoomTypeInventoryDto(
        Long roomTypeId,       // 룸타입 고유 ID
        String roomTypeName,   // 룸타입 명칭 (예: 디럭스 더블)
        long price,            // 박당 가격
        Integer minAvailableCount
) {
    /**
     * Entity를 DTO로 변환하는 정적 팩토리 메서드 예시
     */
    public static RoomTypeInventoryDto from(RoomTypeInventoryDao dao) {
        return new RoomTypeInventoryDto(
                dao.roomTypeId(),
                dao.roomTypeName(),
                dao.price(),
                dao.minAvailableCount()
        );
    }
}
