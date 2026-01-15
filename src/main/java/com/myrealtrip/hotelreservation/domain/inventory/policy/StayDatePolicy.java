package com.myrealtrip.hotelreservation.domain.inventory.policy;

import com.myrealtrip.hotelreservation.domain.exception.InvalidDateRangeException;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class StayDatePolicy {

    /**
     * checkIn ~ checkOut 까지의 날짜 생성한다
     */
    public List<LocalDate> toStayDates(LocalDate checkIn, LocalDate checkOut) {
        if (checkIn == null || checkOut == null || !checkIn.isBefore(checkOut)) {
            throw new InvalidDateRangeException("CheckIn must be before checkOut");
        }

        List<LocalDate> dates = new ArrayList<>();
        LocalDate tempLocalDate = checkIn;
        while (tempLocalDate.isBefore(checkOut)) {
            dates.add(tempLocalDate);
            tempLocalDate = tempLocalDate.plusDays(1);
        }
        return dates;
    }
}
