package com.myrealtrip.hotelreservation.domain.inventory.application.query;

import com.myrealtrip.hotelreservation.domain.inventory.application.dto.RoomTypeInventoryDto;
import com.myrealtrip.hotelreservation.domain.inventory.repository.InventoryRepository;
import com.myrealtrip.hotelreservation.domain.inventory.policy.StayDatePolicy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InventoryQueryService {
    private final InventoryRepository inventoryRepository;
    private final StayDatePolicy stayDatePolicy;

    public List<RoomTypeInventoryDto> getAvailableRoomTypes(Long hotelId, LocalDate checkIn, LocalDate checkOut, Integer roomCount) {
        List<LocalDate> stayDates = stayDatePolicy.toStayDates(checkIn, checkOut);
        return inventoryRepository.findAvailableRoomByHotelId(hotelId, stayDates, roomCount)
                .stream()
                .map(RoomTypeInventoryDto::from)
                .toList();
    }


}
