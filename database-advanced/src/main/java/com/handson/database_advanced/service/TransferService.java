package com.handson.database_advanced.service;

import com.handson.database_advanced.dto.TransferRequest;
import com.handson.database_advanced.entity.Account;
import com.handson.database_advanced.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransferService {

    private final AccountRepository accountRepository;

    // Method 1: JPA  transfer (without SP)
    @Transactional(rollbackFor = Exception.class)
    public void transferUsingJpa(TransferRequest request) {

        Account sender = accountRepository.findById(request.getFromAccount())
            .orElseThrow(() -> new RuntimeException("Sender not found: " + request.getFromAccount()));

        Account receiver = accountRepository.findById(request.getToAccount())
            .orElseThrow(() -> new RuntimeException("Receiver not found: " + request.getToAccount()));

        if (sender.getBalance().compareTo(BigDecimal.valueOf(request.getAmount())) < 0) {
            throw new RuntimeException("Insufficient balance! Available: " + sender.getBalance());
        }

        sender.setBalance(sender.getBalance() - request.getAmount());
        receiver.setBalance(receiver.getBalance() + request.getAmount());

        accountRepository.save(sender);
        accountRepository.save(receiver);

        System.out.println("[JPA TRANSFER] " + request.getFromAccount()
            + " → " + request.getToAccount()
            + " | Amount: " + request.getAmount());
    }

    // Method 2: Stored Procedure  transfer
    @Transactional(rollbackFor = Exception.class)
    public void transferUsingSP(TransferRequest request) {
        accountRepository.callTransferProcedure(
            request.getFromAccount(),
            request.getToAccount(),
            request.getAmount()
        );
        System.out.println("[SP TRANSFER] " + request.getFromAccount()
            + " → " + request.getToAccount()
            + " | Amount: " + request.getAmount());
    }

  
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    // Balance  filter
    public List<Account> getByBalanceRange(Double min, Double max) {
        return accountRepository.findByBalanceRange(min, max);
    }
}