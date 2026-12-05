package com.banking.service;

import com.banking.dto.TransactionResponseDTO;
import com.banking.dto.TransferResponseDTO;

import java.math.BigDecimal;
import java.util.List;

public interface TransactionService {

    //Add money to an account
    TransactionResponseDTO deposit(Long accountId, BigDecimal amount);

    //Deduct money from an account
    TransactionResponseDTO  withdraw(Long accountId, BigDecimal amount);

    //Transfer money between two accounts
    TransferResponseDTO transfer(Long fromAccountId, Long toAccountId, BigDecimal amount);

    //Get account-specific history
    List<TransactionResponseDTO > getTransactionsByAccountId(Long accountId);

    //Get all transactions
    List<TransactionResponseDTO > getAllTransactions();


}
