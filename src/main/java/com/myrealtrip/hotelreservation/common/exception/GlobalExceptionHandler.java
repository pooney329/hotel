package com.myrealtrip.hotelreservation.common.exception;

import com.myrealtrip.hotelreservation.domain.exception.ClientException;
import com.myrealtrip.hotelreservation.domain.exception.enums.ExceptionType;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * catch로 잡아야하는 Client Exception
     */
    @ExceptionHandler(ClientException.class)
    public ResponseEntity<ErrorResponse> handleClientException(ClientException e) {
        log.info("ClientException: {}", e.getMessage());
        return makeResponseMessage(e.getType(), e.getResponseMessage());
    }

    /**
     * 객체 유효성 검사
     */
    @ExceptionHandler(BindException.class)
    ResponseEntity<ErrorResponse> handleObjectValidException(BindException e) {
        log.info("BindException: ", e);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ErrorResponse.getFailResult(String.valueOf(HttpStatus.BAD_REQUEST.value()),
                        getBindExceptionMessage(e)));

    }

    /**
     * 모든 Exception
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception e) {
        log.error("Exception: ", e);
        return makeResponseMessage(ExceptionType.INTERNAL_SERVER_ERROR,
                ExceptionType.INTERNAL_SERVER_ERROR.getText());
    }

    private ResponseEntity<ErrorResponse> makeResponseMessage(ExceptionType type, String msg) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(ErrorResponse.getFailResult(type.getCode(), msg));

    }

    private String getBindExceptionMessage(BindException bindException) {
        try {
            FieldError fieldError = Objects.requireNonNull(bindException.getBindingResult().getFieldError());
            return fieldError.getDefaultMessage();
        } catch (NullPointerException e) {
            return ExceptionType.BAD_REQUEST.getText();
        }
    }

}
