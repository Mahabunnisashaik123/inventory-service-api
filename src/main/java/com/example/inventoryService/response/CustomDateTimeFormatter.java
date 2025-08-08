package com.example.inventoryService.response;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CustomDateTimeFormatter {

    private static final String PATTERN = "yyyy-MM-dd HH:mm:ss";

    public static String now() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern(PATTERN));
    }
}
