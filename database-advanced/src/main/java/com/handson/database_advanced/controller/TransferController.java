package com.handson.database_advanced.controller;

import com.handson.database_advanced.dto.TransferRequest;
import com.handson.database_advanced.entity.Account;
import com.handson.database_advanced.service.TransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bank")
@RequiredArgsConstructor
public class TransferController {

    private final TransferService transferService;

    // JPA  transfer
    @PostMapping("/transfer/jpa")
    public ResponseEntity<String> transferJpa(@RequestBody TransferRequest request) {
        transferService.transferUsingJpa(request);
        return ResponseEntity.ok("JPA Transfer successful!");
    }

    // SP  transfer
    @PostMapping("/transfer/sp")
    public ResponseEntity<String> transferSP(@RequestBody TransferRequest request) {
        transferService.transferUsingSP(request);
        return ResponseEntity.ok("SP Transfer successful!");
    }

    //  accounts 
    @GetMapping("/accounts")
    public ResponseEntity<List<Account>> getAllAccounts() {
        return ResponseEntity.ok(transferService.getAllAccounts());
    }

    // Balance range  filter
    @GetMapping("/accounts/range")
    public ResponseEntity<List<Account>> getByRange(
            @RequestParam Double min,
            @RequestParam Double max) {
        return ResponseEntity.ok(transferService.getByBalanceRange(min, max));
    }
}