package com.myrealtrip.hotelreservation.common.dto.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class Response<T> {

    private final boolean result = true;
    private T data;

    public static Response<Void> success() {
        return new Response<Void>(null);
    }

    public static <T> Response<T> success(T data) {
        return new Response<>(data);
    }

}
