package com.example.demo.interfaceadapters.persistence;

import com.example.demo.core.domain.Account;
import com.example.demo.core.usecase.port.AccountRepositoryPort;
import com.example.demo.interfaceadapters.mapper.AccountMapper;
import com.example.demo.interfaceadapters.persistence.entity.AccountEntity;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AccountRepositoryAdapter implements AccountRepositoryPort {

    private final SpringDataAccountRepository springDataAccountRepository;

    public AccountRepositoryAdapter(SpringDataAccountRepository springDataAccountRepository) {
        this.springDataAccountRepository = springDataAccountRepository;
    }

    @Override
    public Optional<Account> findById(Long id) {
        return springDataAccountRepository.findById(id)
                .map(AccountMapper::toDomain);
    }

    @Override
    public Account save(Account account) {
        AccountEntity saved = springDataAccountRepository.save(AccountMapper.toEntity(account));
        return AccountMapper.toDomain(saved);
    }
}
