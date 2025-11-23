package com.example.demo.application.dto;

import java.math.BigDecimal;

public class AccountDto {

    private Long id;
    private String fullName;
    private BigDecimal balance;

    public AccountDto(Long id, String fullName, BigDecimal balance) {
        this.id = id;
        this.fullName = fullName;
        this.balance = balance;
    }

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public BigDecimal getBalance() { return balance; }
}
