package com.banking.service;

import com.banking.entity.Transaction;

import java.math.BigDecimal;
import java.util.List;

public interface TransactionService {

    //Add money to an account
    Transaction deposit(Long accountId, BigDecimal amount);

    //Deduct money from an account
    Transaction withdraw(Long accountId, BigDecimal amount);

    //Transfer money between two accounts
    Transaction transfer(Long fromAccountId, Long toAccountId, BigDecimal amount);

    //Get account-specific history
    List<Transaction> getTransactionsByAccountId(Long accountId);

    //Get all transactions
    List<Transaction> getAllTransactions();


}
