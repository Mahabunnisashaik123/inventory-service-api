package com.example.inventoryService.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class InventoryKafkaConsumer {

    // Listen to string messages from "inventory-events" topic
    @KafkaListener(topics = KafkaTopics.INVENTORY_EVENT, groupId = "inventory-group")
    public void listenStringMessages(String message) {
        log.info("📥 Received string message from topic '{}': {}", KafkaTopics.INVENTORY_EVENT, message);
        // Business logic here
    }

    // Listen to JSON ProductKafkaEvent from "inventory-products-topic"
    @KafkaListener(topics = KafkaTopics.INVENTORY_TOPIC, groupId = "inventory-group", containerFactory = "kafkaListenerContainerFactory")
    public void listenJsonMessages(ProductKafkaEvent event) {
        log.info("📥 Received JSON ProductKafkaEvent from topic '{}': {}", KafkaTopics.INVENTORY_TOPIC, event);
        // Business logic here
    }
}
