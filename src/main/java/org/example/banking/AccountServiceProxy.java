package org.example.banking;

public class AccountServiceProxy implements AccountService {

    private final AccountService realService;

    public AccountServiceProxy(AccountService realService) {
        this.realService = realService;
    }

    @Override
    public void withdraw(String accountId, double amount) {
        long start = System.currentTimeMillis();
        System.out.println("LOG: withdraw called with " + accountId + ", " + amount);

        realService.withdraw(accountId, amount); // delegat to real

        System.out.println("LOG: took " + (System.currentTimeMillis() - start) + " ms");
    }
}
