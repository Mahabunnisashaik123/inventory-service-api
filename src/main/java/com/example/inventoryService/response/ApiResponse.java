package com.example.inventoryService.response;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ApiResponse<T> {

    private int statusCode;
    private String message;
    private T data;
    private String timestamp;

    public static <T> ApiResponse<T> of(ApiCode code, T data, String timestamp) {
        return ApiResponse.<T>builder()
                .statusCode(code.getStatusCode())
                .message(code.getMessage())
                .data(data)
                .timestamp(timestamp)
                .build();
    }

    public static <T> ApiResponse<T> error(int statusCode, String message, String timestamp) {
        return ApiResponse.<T>builder()
                .statusCode(statusCode)
                .message(message)
                .data(null)
                .timestamp(timestamp)
                .build();
    }
}
