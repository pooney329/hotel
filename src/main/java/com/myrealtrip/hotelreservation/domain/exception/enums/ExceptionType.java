package com.myrealtrip.hotelreservation.domain.exception.enums;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ExceptionType {

    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "서버에서 에러가 발생했습니다.(관리자 문의)"),
    NOT_IMPLEMENTED(HttpStatus.NOT_IMPLEMENTED, "서버에서 지원하지 않습니다."),

    BAD_REQUEST(HttpStatus.BAD_REQUEST, "잘못된 요청입니다."),

    NOT_FOUND(HttpStatus.NOT_FOUND, "대상이 없습니다."),
    CONFLICT(HttpStatus.CONFLICT, "중복된 값이 존재합니다."),

    SELF_DEFINITION_ERROR(HttpStatus.PRECONDITION_REQUIRED, "자체정의"),
    ENUM_NOT_FOUND(HttpStatus.NOT_FOUND, "선택 값이 없습니다."),

    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "인증에 오류가 있습니다."),
    FORBIDDEN(HttpStatus.FORBIDDEN, "권한이 없습니다."),

    EXPIRE_AUTHENTICATION(HttpStatus.UNAUTHORIZED, "인증이 만료되었습니다. 로그인 후 이용 해주세요."),
    LOG_OUT(HttpStatus.NO_CONTENT, "로그아웃이 성공적으로 되었습니다."),

    PAYMENT_FAILED(HttpStatus.BAD_REQUEST, "결제에 실패했습니다."),
    ;

    private final HttpStatus httpStatus;

    private final String code;
    private final String text;



    ExceptionType(HttpStatus httpStatus, String text) {
        this.httpStatus = httpStatus;
        this.code = String.valueOf(httpStatus.value());
        this.text = text;
    }

    ExceptionType(HttpStatus httpStatus, String code, String text) {
        this.httpStatus = httpStatus;
        this.code = code;
        this.text = text;
    }
}
