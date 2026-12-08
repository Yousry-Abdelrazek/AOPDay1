package org.example.banking;

// the contract both the real object and the proxy follow
public interface AccountService {
    void withdraw(String accountId, double amount);
}
