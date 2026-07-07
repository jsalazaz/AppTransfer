package com.ensitech.transfer;

import java.util.concurrent.ConcurrentHashMap;

public class AccountService {
    private final ConcurrentHashMap<String, Account> accounts = new ConcurrentHashMap<>();

    public AccountService() {
        accounts.put("A1", new Account("A1", 1000));
        accounts.put("A2", new Account("A2", 500));
    }

    public Account getAccount(String id) {
        return accounts.get(id);
    }

    public synchronized boolean transfer(String fromId, String toId, double amount) {
        Account from = accounts.get(fromId);
        Account to = accounts.get(toId);
        if (from == null || to == null || from.getBalance() < amount) return false;
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        return true;
    }
}
