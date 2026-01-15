package com.myrealtrip.hotelreservation.domain.inventory.presentation;

import com.myrealtrip.hotelreservation.domain.inventory.presentation.dto.RoomTypeInventoryResponse;
import com.myrealtrip.hotelreservation.common.dto.base.Response;
import com.myrealtrip.hotelreservation.domain.inventory.application.query.InventoryQueryService;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/hotels")
public class InventoryController {

    private final InventoryQueryService inventoryQueryService;


    /**
     * 특정 호텔({hotelId}) 내 예약 가능한 룸타입 및 재고 목록 조회
     */
    @GetMapping("/{hotelId}/inventories/available-rooms")
    public Response<List<RoomTypeInventoryResponse>> getAvailableRooms(
            @PathVariable @NotNull Long hotelId, // 호텔 식별은 Path Variable로 변경
            @RequestParam @NotNull LocalDate checkIn,
            @RequestParam @NotNull LocalDate checkOut,
            @RequestParam @Min(1) Integer roomCount
    ) {
        List<RoomTypeInventoryResponse> result =
                inventoryQueryService.getAvailableRoomTypes(hotelId, checkIn, checkOut, roomCount)
                        .stream().map(RoomTypeInventoryResponse::from)
                        .toList();

        return Response.success(result);
    }


}
