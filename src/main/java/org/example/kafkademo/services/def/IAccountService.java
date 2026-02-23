package org.example.kafkademo.services.def;

import org.example.kafkademo.dto.Account;

public interface IAccountService {
    public void createAccount(Account account);

    public void updateAccount(Account account);

    public Account getAccount(Integer accountNumber);

    public void deleteAccount(Integer accountNumber);
}
