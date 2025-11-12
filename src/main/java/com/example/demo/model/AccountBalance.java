package com.example.demo.model;


public class AccountBalance {
    private final String accountId;
    private final Integer balance;

    public AccountBalance(String accountId, Integer balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

    public String getAccountId() {
        return accountId;
    }

    public Integer getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return "AccountBalance{" +
                "accountId='" + accountId + '\'' +
                ", balance=" + balance +
                '}';
    }
}