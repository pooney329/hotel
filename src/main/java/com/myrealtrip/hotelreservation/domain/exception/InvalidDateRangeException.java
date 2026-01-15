package com.myrealtrip.hotelreservation.domain.exception;

import com.myrealtrip.hotelreservation.domain.exception.enums.ExceptionType;

public class InvalidDateRangeException extends ClientException {
    public InvalidDateRangeException() {
        super(ExceptionType.BAD_REQUEST);
    }

    public InvalidDateRangeException(String message) {
        super(ExceptionType.BAD_REQUEST, message);
    }

    public InvalidDateRangeException(String message, String responseMessage) {
        super(ExceptionType.BAD_REQUEST, message, responseMessage);
    }
}
