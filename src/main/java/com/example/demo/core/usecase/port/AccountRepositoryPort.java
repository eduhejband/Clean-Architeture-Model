package com.example.demo.core.usecase.port;

import com.example.demo.core.domain.Account;

import java.util.Optional;

public interface AccountRepositoryPort {

    Optional<Account> findById(Long id);

    Account save(Account account);
}
