package com.banking.service;

import com.banking.entity.Account;

import java.util.List;

public interface AccountService {

    //create new account
    Account createAccount(Account account);

    //get all bank account
    List<Account> getAllAccounts();

    //get by account Id
    Account getAccountById(Long id);

    //update account by Id
    Account updateAccount(Long id, Account account);

    //delete by account Id
    void deleteAccount(Long id);


}
