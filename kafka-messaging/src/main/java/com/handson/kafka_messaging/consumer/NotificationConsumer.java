package com.handson.kafka_messaging.consumer;

import com.handson.kafka_messaging.model.TransferEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    @KafkaListener(topics = "money-transferred", groupId = "notification-group")
    public void handleNotification(TransferEvent event) {
        System.out.println("[NOTIFICATION] SMS Sent! Transfer of Rs."
                + event.getAmount()
                + " from " + event.getFromAccount()
                + " to " + event.getToAccount());
    }
}