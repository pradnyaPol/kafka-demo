package org.example.kafkademo.services.impl;

import org.example.kafkademo.db.repositories.IAccountRepo;
import org.example.kafkademo.dto.Account;
import org.example.kafkademo.services.def.IAccountService;
import org.example.kafkademo.utility.DtoEntityMapper;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements IAccountService {

    private final IAccountRepo accountRepo;
    private final DtoEntityMapper dtoEntityMapper;

    @Autowired
    public AccountServiceImpl(IAccountRepo accountRepo, DtoEntityMapper dtoEntityMapper) {
        this.accountRepo = accountRepo;
        this.dtoEntityMapper = dtoEntityMapper;
    }

    @Override
    public void createAccount(Account account) {
        org.example.kafkademo.db.entities.Account accountEntity =
                (org.example.kafkademo.db.entities.Account) this.dtoEntityMapper
                        .convertModel(account, new org.example.kafkademo.db.entities.Account());
        this.accountRepo.save(accountEntity);
    }

    @Override
    public void updateAccount(Account account) {
        org.example.kafkademo.db.entities.Account accountEntity =
                (org.example.kafkademo.db.entities.Account) this.dtoEntityMapper
                        .convertModel(account, new org.example.kafkademo.db.entities.Account());
        this.accountRepo.save(accountEntity);
    }

    @Override
    public Account getAccount(Integer accountNumber) {
        org.example.kafkademo.db.entities.Account accountEntity = accountRepo.getReferenceById(accountNumber);
        return  (Account) this.dtoEntityMapper.convertModel(accountEntity, new Account());
    }

    @Override
    public void deleteAccount(Integer accountNumber) {
        org.example.kafkademo.db.entities.Account accountEntity =
                this.accountRepo.getReferenceById(accountNumber);
        this.accountRepo.delete(accountEntity);
    }
}
