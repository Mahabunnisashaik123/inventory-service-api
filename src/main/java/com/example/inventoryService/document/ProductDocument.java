package com.example.inventoryService.document;

import java.time.format.DateTimeFormatter;
import java.time.ZonedDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Document(collection = "products")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProductDocument {

    @Id
    private String id;

    private String name;
    private String description;
    private Double price;
    private Integer quantity;
    private String category;
    private String createdAt;
    private String updatedAt;

    public void setTimestampsOnCreate() {
        String timestamp = getCurrentFormattedTime();
        this.createdAt = timestamp;
        this.updatedAt = timestamp;
    }

    public void setUpdatedAtNow() {
        this.updatedAt = getCurrentFormattedTime();
    }

    private String getCurrentFormattedTime() {
        return ZonedDateTime.now(java.time.ZoneId.of("Asia/Kolkata"))
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    }
}
