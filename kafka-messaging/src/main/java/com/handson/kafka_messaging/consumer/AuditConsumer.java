package com.handson.kafka_messaging.consumer;

import com.handson.kafka_messaging.model.TransferEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class AuditConsumer {

    @KafkaListener(topics = "money-transferred", groupId = "audit-group")
    public void handleAudit(TransferEvent event) {
        System.out.println("[AUDIT] Transaction Logged: "
                + event.getFromAccount() + " -> "
                + event.getToAccount()
                + " | Amount: Rs." + event.getAmount()
                + " | Time: " + event.getTimestamp());
    }
}