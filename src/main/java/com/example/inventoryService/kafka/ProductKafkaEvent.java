package com.example.inventoryService.kafka;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductKafkaEvent implements Serializable {

    private String productId;
    private String productName;
    private String action; // e.g., CREATED, UPDATED, DELETED
    private String timestamp;
}
