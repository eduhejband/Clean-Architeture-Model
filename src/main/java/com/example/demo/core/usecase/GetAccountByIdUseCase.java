package com.example.demo.core.usecase;

import com.example.demo.core.domain.Account;
import com.example.demo.core.usecase.port.AccountRepositoryPort;
import com.example.demo.core.usecase.port.CacheClientPort;

import java.util.Optional;

public class GetAccountByIdUseCase {

    private final AccountRepositoryPort accountRepository;
    private final CacheClientPort cacheClient;

    public GetAccountByIdUseCase(AccountRepositoryPort accountRepository,
                                 CacheClientPort cacheClient) {
        this.accountRepository = accountRepository;
        this.cacheClient = cacheClient;
    }

    public Optional<Account> execute(Long id) {
        String cacheKey = "account:" + id;

        Optional<Account> cached = cacheClient.get(cacheKey, Account.class);
        if (cached.isPresent()) {
            return cached;
        }

        Optional<Account> account = accountRepository.findById(id);

        account.ifPresent(acc -> cacheClient.put(cacheKey, acc));

        return account;
    }
}
