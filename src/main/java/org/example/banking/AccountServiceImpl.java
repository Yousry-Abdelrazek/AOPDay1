package org.example.banking;

// the real object - pure business logic, nothing else
public class AccountServiceImpl implements AccountService {

    @Override
    public void withdraw(String accountId, double amount) {
        System.out.println("Withdrawing " + amount + " from " + accountId);
    }
}
