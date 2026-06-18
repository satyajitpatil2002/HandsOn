package com.handson.kafka_messaging.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransferEvent {
    private String fromAccount;
    private String toAccount;
    private Double amount;
    private String currency;
    private String timestamp;
}