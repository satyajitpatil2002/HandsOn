package com.handson.kafka_messaging.consumer;

import com.handson.kafka_messaging.model.TransferEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class FraudDetectionConsumer {

    private static final double THRESHOLD = 10000.0;

    @KafkaListener(topics = "money-transferred", groupId = "fraud-group")
    public void handleFraud(TransferEvent event) {
        if (event.getAmount() > THRESHOLD) {
            System.out.println("[FRAUD] ALERT! Suspicious transfer of Rs."
                    + event.getAmount()
                    + " from " + event.getFromAccount());
        } else {
            System.out.println("[FRAUD] SAFE. Amount Rs."
                    + event.getAmount() + " is within limit.");
        }
    }
}