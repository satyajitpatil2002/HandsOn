package com.handson.kafka_messaging.producer;

import com.handson.kafka_messaging.model.TransferEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.kafka.core.KafkaTemplate;

@Service
@RequiredArgsConstructor
public class TransferProducer {

    private final KafkaTemplate<String, TransferEvent> kafkaTemplate;

    public void sendTransfer(TransferEvent event) {
        kafkaTemplate.send("money-transferred", event);
        System.out.println("[PRODUCER] Message sent to Kafka: " + event);
    }
}