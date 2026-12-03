package com.banking.service.Impl;

import com.banking.entity.Account;
import com.banking.entity.Customer;
import com.banking.exception.DuplicateEmailException;
import com.banking.repository.AccountRepository;
import com.banking.repository.CustomerRepository;
import com.banking.service.AccountService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    public AccountServiceImpl(AccountRepository accountRepository, CustomerRepository customerRepository) {
        this.accountRepository = accountRepository;
        this.customerRepository=customerRepository;
    }

    @Override
    public Account createAccount(Account account) {
         // checking whether the Account is already exist or not
        if (accountRepository.existsByAccountNumber(account.getAccountNumber())) {
            throw new DuplicateEmailException(
                    "Account number already exists: " + account.getAccountNumber());
        }


        Long customerId=account.getCustomer().getId();
        //fetching customer records from DB
        Customer customer=customerRepository.findById(customerId)
                .orElseThrow(()-> new RuntimeException(
                        "Customer not found With ID: " + customerId));
        account.setCustomer(customer);

        return accountRepository.save(account);
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Override
    public Account getAccountById(Long id) {
        return accountRepository.findById(id).orElse(null);
    }

    @Override
    public Account updateAccount(Long id, Account account) {
        Account existingAccount = accountRepository.findById(id).orElse(null);

        if (existingAccount != null) {
            existingAccount.setAccountType(account.getAccountType());
            existingAccount.setBalance(account.getBalance());
            existingAccount.setStatus(account.getStatus());

            return accountRepository.save(existingAccount);
        }

        return null;
    }

    @Override
    public void deleteAccount(Long id) {
        accountRepository.deleteById(id);
    }

}
