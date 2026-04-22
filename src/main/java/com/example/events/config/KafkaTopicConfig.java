package com.example.events.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Value("${app.kafka.topics.order-created}") private String orderCreated;
    @Value("${app.kafka.topics.order-updated}") private String orderUpdated;
    @Value("${app.kafka.topics.order-cancelled}") private String orderCancelled;

    @Bean public NewTopic orderCreatedTopic() { return TopicBuilder.name(orderCreated).partitions(3).replicas(1).build(); }
    @Bean public NewTopic orderUpdatedTopic() { return TopicBuilder.name(orderUpdated).partitions(3).replicas(1).build(); }
    @Bean public NewTopic orderCancelledTopic() { return TopicBuilder.name(orderCancelled).partitions(3).replicas(1).build(); }
}
