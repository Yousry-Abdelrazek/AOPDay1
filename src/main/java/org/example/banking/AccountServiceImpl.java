package org.example.banking;

public class AccountServiceImpl implements AccountService {

    @Override
    public void withdraw(String accountId, double amount) {
        System.out.println("Withdrawing " + amount + " from " + accountId);
    }
}
