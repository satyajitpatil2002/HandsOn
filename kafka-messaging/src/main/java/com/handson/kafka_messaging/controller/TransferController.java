package com.handson.kafka_messaging.controller;

import com.handson.kafka_messaging.model.TransferEvent;
import com.handson.kafka_messaging.producer.TransferProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TransferController {

    private final TransferProducer producer;

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestBody TransferEvent event) {
        event.setTimestamp(LocalDateTime.now().toString());
        producer.sendTransfer(event);
        return ResponseEntity.ok("Transfer initiated successfully!");
    }
}