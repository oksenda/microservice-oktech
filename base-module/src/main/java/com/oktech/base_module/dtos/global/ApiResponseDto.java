package com.oktech.base_module.dtos.global;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ApiResponseDto<T> {
    private String id;
    private String code;
    private String message;
    private T data;

    public ApiResponseDto(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public ApiResponseDto(String code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }


    public static <T> ApiResponseDto<T> success(T data) {
        return new ApiResponseDto<>("200", "Success", data);
    }

    public static <T> ApiResponseDto<T> success(String message, T data) {
        return new ApiResponseDto<>("200", message, data);
    }

    public static <T> ApiResponseDto<T> successNoData() {
        return new ApiResponseDto<>("200", "Success", null);
    }

    public static <T> ApiResponseDto<T> created(T data) {
        return new ApiResponseDto<>("201", "Data berhasil dibuat", data);
    }


    public static <T> ApiResponseDto<T> badRequest(String message) {
        return new ApiResponseDto<>("400", message);
    }

    public static <T> ApiResponseDto<T> unauthorized(String message) {
        return new ApiResponseDto<>("401", message);
    }

    public static <T> ApiResponseDto<T> forbidden(String message) {
        return new ApiResponseDto<>("403", message);
    }

    public static <T> ApiResponseDto<T> notFound(String message) {
        return new ApiResponseDto<>("404", message);
    }

    public static <T> ApiResponseDto<T> conflict(String message) {
        return new ApiResponseDto<>("409", message);
    }


    public static <T> ApiResponseDto<T> internalError(String message) {
        return new ApiResponseDto<>("500", message);
    }

    public static <T> ApiResponseDto<T> error(String code, String message) {
        return new ApiResponseDto<>(code, message);
    }

    public static <T> ApiResponseDto<T> error(String code, String message, T data) {
        return new ApiResponseDto<>(code, message, data);
    }
}
