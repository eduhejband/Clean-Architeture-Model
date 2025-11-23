package com.example.demo.interfaceadapters.controller;

import com.example.demo.application.dto.AccountDto;
import com.example.demo.core.domain.Account;
import com.example.demo.core.usecase.GetAccountByIdUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final GetAccountByIdUseCase getAccountByIdUseCase;

    public AccountController(GetAccountByIdUseCase getAccountByIdUseCase) {
        this.getAccountByIdUseCase = getAccountByIdUseCase;
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountDto> getById(@PathVariable Long id) {
        return getAccountByIdUseCase.execute(id)
                .map(this::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    private AccountDto toDto(Account account) {
        return new AccountDto(
                account.getId(),
                account.getFullName(),
                account.getBalance()
        );
    }
}
