package com.banking.service.Impl;

import com.banking.dto.TransactionResponseDTO;
import com.banking.dto.TransferResponseDTO;
import com.banking.entity.Account;
import com.banking.entity.Transaction;
import com.banking.exception.*;
import com.banking.repository.AccountRepository;
import com.banking.repository.TransactionRepository;
import com.banking.service.TransactionService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final TransactionMapper transactionMapper;

    public TransactionServiceImpl(TransactionRepository transactionRepository, AccountRepository accountRepository, TransactionMapper transactionMapper) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.transactionMapper = transactionMapper;
    }

    // Validating the Transaction amount must be greater than zero
    private void validateAmount(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidTransactionAmountException(
                    "Transaction amount must be greater than zero");
        }
    }

    @Override
    @Transactional
    public TransactionResponseDTO deposit(Long accountId, BigDecimal amount) {

        validateAmount(amount);// validating amount it should be Zero.

        // getting account from accountId
        Account account=getAccount(accountId);

        //Adding (deposit) amount to the account
        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);

        Transaction transaction =saveTransaction(
                account,"DEPOSIT", amount, "Money deposited"
        );

        return transactionMapper.toDTO(transaction);
    }

    @Override
    @Transactional
    public TransactionResponseDTO  withdraw(Long accountId, BigDecimal amount) {

        validateAmount(amount);
        Account account=getAccount(accountId);
        if(account.getBalance().compareTo(amount)<0)
        {
            throw new InsufficientBalanceException("Insufficient balance");
        }
        account.setBalance(account.getBalance().subtract(amount));
        accountRepository.save(account);
        Transaction transaction = saveTransaction(
                account, "WITHDRAWAL", amount, "Money withdrawn"
        );

        return transactionMapper.toDTO(transaction);
    }

    @Override
    @Transactional
    public TransferResponseDTO transfer(Long fromAccountId, Long toAccountId,
                                        BigDecimal amount) {

        validateAmount(amount);

        if (fromAccountId.equals(toAccountId)) {
            throw new SameAccountTransferException(
                    "Cannot transfer to the same account"
            );
        }

        Account fromAccount = getAccount(fromAccountId);
        Account toAccount = getAccount(toAccountId);

        if (fromAccount.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
        toAccount.setBalance(toAccount.getBalance().add(amount));

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        Transaction debitTransaction = saveTransaction(
                fromAccount,
                "WITHDRAWAL",
                amount,
                "Money transferred to account " + toAccount.getAccountNumber()
        );

        Transaction creditTransaction = saveTransaction(
                toAccount,
                "DEPOSIT",
                amount,
                "Money received from account " + fromAccount.getAccountNumber()
        );

        TransferResponseDTO response = new TransferResponseDTO();

        response.setDebitTransaction(transactionMapper.toDTO(debitTransaction));
        response.setCreditTransaction(transactionMapper.toDTO(creditTransaction));

        return response;
    }

    @Override
    public List<TransactionResponseDTO> getTransactionsByAccountId(Long accountId) {

        getAccount(accountId);

        return transactionRepository.findByAccountId(accountId)
                .stream()
                .map(transactionMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<TransactionResponseDTO> getAllTransactions() {
        return transactionRepository.findAll()
                .stream()
                .map(transactionMapper::toDTO)
                .collect(Collectors.toList());
    }

    //getting account from accountID
    private Account getAccount(Long accountId)
    {
        Account account= accountRepository.findById(accountId)
                .orElseThrow(()->
                        new AccountNotFoundException(
                                "Account not found with ID: "+ accountId
                        ));
        if(!"ACTIVE".equalsIgnoreCase(account.getStatus()))
        {
            throw new InactiveAccountException(
                    "Account is not active. Current status: " + account.getStatus()
            );
        }

        return account;
    }


    //Saving the transaction records
    private Transaction saveTransaction(Account account,String type,BigDecimal amount,String description)
    {
        Transaction transaction = new Transaction();

        transaction.setAccount(account);
        transaction.setTransactionType(type);
        transaction.setAmount(amount);
        transaction.setDescription(description);
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setStatus("SUCCESS");

        return transactionRepository.save(transaction);
    }


}
