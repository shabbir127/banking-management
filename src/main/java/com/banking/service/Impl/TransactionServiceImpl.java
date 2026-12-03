package com.banking.service.Impl;

import com.banking.entity.Account;
import com.banking.entity.Transaction;
import com.banking.exception.AccountNotFoundException;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidTransactionAmountException;
import com.banking.exception.SameAccountTransferException;
import com.banking.repository.AccountRepository;
import com.banking.repository.TransactionRepository;
import com.banking.service.TransactionService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;


    public TransactionServiceImpl(TransactionRepository transactionRepository, AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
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
    public Transaction deposit(Long accountId, BigDecimal amount) {

        validateAmount(amount);// validating amount it should be Zero.

        // getting account from accountId
        Account account=getAccount(accountId);

        //Adding (deposit) amount to the account
        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);

        return saveTransaction(account, "DEPOSIT", amount, "Money deposited");
    }

    @Override
    @Transactional
    public Transaction withdraw(Long accountId, BigDecimal amount) {

        validateAmount(amount);
        Account account=getAccount(accountId);
        if(account.getBalance().compareTo(amount)<0)
        {
            throw new InsufficientBalanceException("Insufficient balance");
        }
        account.setBalance(account.getBalance().subtract(amount));
        accountRepository.save(account);

        return saveTransaction(account,"WITHDRAWAL ",amount,"Money withdrawn ");
    }

    @Override
    public Transaction transfer(Long fromAccountId, Long toAccountId, BigDecimal amount) {

        validateAmount(amount);

        if(fromAccountId.equals(toAccountId))
        {
            throw new SameAccountTransferException("cannot transfer to the same account");
        }

        Account fromAccount = getAccount(fromAccountId);
        Account toAccount = getAccount(toAccountId);

        if (fromAccount.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
        toAccount.setBalance(toAccount.getBalance().add(amount));

        saveTransaction(fromAccount, "WithDrawal ",amount,"Money transfer to account "+toAccountId);

        return saveTransaction(toAccount, "DEPOSIT", amount,
                "Money received from account " + fromAccountId);
    }

    @Override
    public List<Transaction> getTransactionsByAccountId(Long accountId) {

        getAccount(accountId);
        return transactionRepository.findByAccountId(accountId);
    }

    @Override
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    //getting account from accountID
    private Account getAccount(Long accountId)
    {
        return accountRepository.findById(accountId)
                .orElseThrow(()->
                        new AccountNotFoundException(
                                "Account not found with ID: "+ accountId
                        ));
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
