package com.example.demo.interfaceadapters.mapper;


import com.example.demo.core.domain.Account;
import com.example.demo.interfaceadapters.persistence.entity.AccountEntity;

public class AccountMapper {

    public static Account toDomain(AccountEntity e) {
        if (e == null) return null;
        return new Account(
                e.getId(),
                e.getFirstName(),
                e.getLastName(),
                e.getBalance()
        );
    }

    public static AccountEntity toEntity(Account domain) {
        AccountEntity e = new AccountEntity();
        e.setId(domain.getId());
        e.setFirstName(domain.getFirstName());
        e.setLastName(domain.getLastName());
        e.setBalance(domain.getBalance());
        return e;
    }
}
