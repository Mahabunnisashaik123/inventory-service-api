package com.example.inventoryService.exception;

import com.example.inventoryService.response.ApiCode;
import com.example.inventoryService.response.ApiResponse;
import com.example.inventoryService.response.CustomDateTimeFormatter;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@Autowired
    private static Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleResourceNotFound(ResourceNotFoundException ex) {
        log.warn("ResourceNotFoundException: {}", ex.getMessage());
        return new ResponseEntity<>(
                ApiResponse.of(ApiCode.NOT_FOUND, ex.getMessage(), CustomDateTimeFormatter.now()),
                HttpStatus.NOT_FOUND
        );
    }
    
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleProductNotFound(ProductNotFoundException ex) {
        log.warn("ProductNotFoundException: {}", ex.getMessage());
        return new ResponseEntity<>(
                ApiResponse.of(ApiCode.NOT_FOUND, ex.getMessage(), CustomDateTimeFormatter.now()),
                HttpStatus.NOT_FOUND
        );
    }


    @ExceptionHandler(InvalidRequestException.class)
    public ResponseEntity<ApiResponse<String>> handleInvalidRequest(InvalidRequestException ex) {
        log.warn("InvalidRequestException: {}", ex.getMessage());
        return new ResponseEntity<>(
                ApiResponse.of(ApiCode.BAD_REQUEST, ex.getMessage(), CustomDateTimeFormatter.now()),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

        log.error("Validation errors: {}", errors);
        return new ResponseEntity<>(
                ApiResponse.of(ApiCode.BAD_REQUEST, errors, CustomDateTimeFormatter.now()),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiResponse<String>> handleConstraintViolation(ConstraintViolationException ex) {
        log.error("ConstraintViolationException: {}", ex.getMessage());
        return new ResponseEntity<>(
                ApiResponse.of(ApiCode.BAD_REQUEST, ex.getMessage(), CustomDateTimeFormatter.now()),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<String>> handleGenericException(Exception ex) {
        log.error("Unhandled Exception: {}", ex.getMessage(), ex);
        return new ResponseEntity<>(
                ApiResponse.of(ApiCode.SERVER_ERROR, "Something went wrong!", CustomDateTimeFormatter.now()),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}
