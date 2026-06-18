package com.handson.kafka_messaging.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic transferTopic() {
        return TopicBuilder.name("money-transferred")
                           .partitions(2)
                           .replicas(1)
                           .build();
    }
}