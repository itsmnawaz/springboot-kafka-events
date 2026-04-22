package com.example.events.consumer;

import com.example.events.dto.OrderEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class OrderEventConsumer {

    @KafkaListener(
        topics = "${app.kafka.topics.order-created}",
        groupId = "${spring.kafka.consumer.group-id}"
    )
    public void handleOrderCreated(
            @Payload OrderEvent event,
            @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header(KafkaHeaders.OFFSET) long offset) {

        log.info("Consumed ORDER_CREATED | orderId={} customerId={} topic={} partition={} offset={}",
                event.getOrderId(), event.getCustomerId(), topic, partition, offset);
        // e.g. trigger inventory reservation, send confirmation email, etc.
    }

    @KafkaListener(
        topics = "${app.kafka.topics.order-updated}",
        groupId = "${spring.kafka.consumer.group-id}"
    )
    public void handleOrderUpdated(@Payload OrderEvent event) {
        log.info("Consumed ORDER_UPDATED | orderId={} newStatus={}", event.getOrderId(), event.getStatus());
        // e.g. notify fulfillment service
    }

    @KafkaListener(
        topics = "${app.kafka.topics.order-cancelled}",
        groupId = "${spring.kafka.consumer.group-id}"
    )
    public void handleOrderCancelled(@Payload OrderEvent event) {
        log.info("Consumed ORDER_CANCELLED | orderId={} customerId={}", event.getOrderId(), event.getCustomerId());
        // e.g. trigger refund process, release inventory
    }
}
