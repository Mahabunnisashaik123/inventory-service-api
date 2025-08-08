package com.example.inventoryService.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class InventoryKafkaProducer {

    @Autowired
    private KafkaTemplate<String, String> stringKafkaTemplate;

    @Autowired
    private KafkaTemplate<String, ProductKafkaEvent> jsonKafkaTemplate;

    public void sendStringEvent(String message) {
        log.info("📤 Publishing string message to topic '{}': {}", KafkaTopics.INVENTORY_EVENT, message);
        stringKafkaTemplate.send(KafkaTopics.INVENTORY_EVENT, message);
    }

    public void sendJsonEvent(ProductKafkaEvent event) {
        log.info("📤 Publishing JSON event to topic '{}': {}", KafkaTopics.INVENTORY_TOPIC, event);
        jsonKafkaTemplate.send(KafkaTopics.INVENTORY_TOPIC, event);
    }
}
