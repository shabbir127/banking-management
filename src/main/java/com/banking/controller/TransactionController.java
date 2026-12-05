package com.banking.controller;

import com.banking.dto.TransactionResponseDTO;
import com.banking.dto.TransferResponseDTO;
import com.banking.entity.Transaction;
import com.banking.entity.TransferResponse;
import com.banking.service.TransactionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;


@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;


    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/deposit/{accountId}")
    public ResponseEntity<TransactionResponseDTO> deposit(@PathVariable Long accountId, @RequestParam BigDecimal amount)
    {
       return new ResponseEntity<>(
               transactionService.deposit(accountId,amount), HttpStatus.CREATED);
    }

    @PostMapping("/withdraw/{accountId}")
    public ResponseEntity<TransactionResponseDTO> withdraw(
            @PathVariable Long accountId,
            @RequestParam BigDecimal amount) {

        return new ResponseEntity<>(
                transactionService.withdraw(accountId, amount),
                HttpStatus.CREATED);
    }

    @PostMapping("/transfer")
    public ResponseEntity<TransferResponseDTO> transfer(
            @RequestParam Long fromAccountId,
            @RequestParam Long toAccountId,
            @RequestParam BigDecimal amount) {

        return new ResponseEntity<>(
                transactionService.transfer(fromAccountId, toAccountId, amount),
                HttpStatus.CREATED);
    }

    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<TransactionResponseDTO>> getTransactionsByAccountId(
            @PathVariable Long accountId) {

        return ResponseEntity.ok(
                transactionService.getTransactionsByAccountId(accountId));
    }

    @GetMapping
    public ResponseEntity<List<TransactionResponseDTO>> getAllTransactions() {

        return ResponseEntity.ok(
                transactionService.getAllTransactions());
    }

}
