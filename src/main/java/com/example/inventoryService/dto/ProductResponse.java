package com.example.inventoryService.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProductResponse {

    private String id;
    private String name;
    private String description;
    private Double price;
    private Integer quantity;
    private String category;
    private String createdAt;
    private String updatedAt;
}
