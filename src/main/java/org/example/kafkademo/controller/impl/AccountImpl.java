package org.example.kafkademo.controller.impl;

import org.example.kafkademo.controller.def.IAccount;
import org.example.kafkademo.dto.Account;
import org.example.kafkademo.services.def.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountImpl implements IAccount {

    IAccountService accountService;
    @Autowired
    public AccountImpl(IAccountService accountService) {
        this.accountService = accountService;
    }

    @Override
    public ResponseEntity<?> getAccount(Integer accountNumber) {
        Account account = accountService.getAccount(accountNumber);
        return  new ResponseEntity<>(account, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> createAccount(Account account) {

        accountService.createAccount(account);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity updateAccount(Account account) {
        return null;
    }

    @Override
    public ResponseEntity deleteAccount(Integer accountNumber) {
        return null;
    }
}
