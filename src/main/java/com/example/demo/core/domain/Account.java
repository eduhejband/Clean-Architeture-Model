package com.example.demo.core.domain;

import java.math.BigDecimal;

public class Account {

    private final Long id;
    private final String firstName;
    private final String lastName;
    private final BigDecimal balance;

    public Account(Long id, String firstName, String lastName, BigDecimal balance) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.balance = balance;
    }

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public BigDecimal getBalance() { return balance; }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}
