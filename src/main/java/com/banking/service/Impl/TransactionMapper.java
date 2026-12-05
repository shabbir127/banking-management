package com.banking.service.Impl;

import com.banking.dto.TransactionResponseDTO;
import com.banking.entity.Transaction;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {

    public TransactionResponseDTO toDTO(Transaction transaction) {

        TransactionResponseDTO response = new TransactionResponseDTO();

        response.setId(transaction.getId());
        response.setTransactionType(transaction.getTransactionType());
        response.setAmount(transaction.getAmount());
        response.setDescription(transaction.getDescription());
        response.setTransactionDate(transaction.getTransactionDate());
        response.setStatus(transaction.getStatus());

        response.setAccountId(transaction.getAccount().getId());
        response.setAccountNumber(transaction.getAccount().getAccountNumber());

        return response;

    }

}
