package com.ecommerce.product.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Kafka Producer Service - publishes product events to Kafka topics
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private static final String PRODUCT_DELETE_TOPIC = "product-delete-events";

    /**
     * Publish product delete event to Kafka
     */
    public void publishProductDeleteEvent(String productId, String productName) {
        try {
            Map<String, Object> event = new HashMap<>();
            event.put("productId", productId);
            event.put("productName", productName);
            event.put("eventType", "PRODUCT_DELETED");
            event.put("timestamp", LocalDateTime.now());

            String eventMessage = event.toString();
            kafkaTemplate.send(PRODUCT_DELETE_TOPIC, productId, eventMessage);
            log.info("Product delete event published for productId: {}", productId);
        } catch (Exception e) {
            log.error("Error publishing product delete event to Kafka", e);
            throw new RuntimeException("Failed to publish product delete event", e);
        }
    }
}
