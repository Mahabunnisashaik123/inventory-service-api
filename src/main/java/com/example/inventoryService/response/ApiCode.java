package com.example.inventoryService.response;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ApiCode {

    SUCCESS(200, "Operation Successful"),
    CREATED(201, "Resource Created Successfully"),
    UPDATED(200, "Resource Updated Successfully"),
    DELETED(200, "Resource Deleted Successfully"),
    NOT_FOUND(404, "Resource Not Found"),
    BAD_REQUEST(400, "Bad Request"),
    VALIDATION_ERROR(422, "Validation Failed"),
    SERVER_ERROR(500, "Internal Server Error");

    private final int statusCode;
    private final String message;
}
