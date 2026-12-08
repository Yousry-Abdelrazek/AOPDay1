package org.example.banking;

// hand-written static proxy - the extra stuff lives here, the business class never changed
public class AccountServiceProxy implements AccountService {

    private final AccountService realService;

    public AccountServiceProxy(AccountService realService) {
        this.realService = realService;
    }

    @Override
    public void withdraw(String accountId, double amount) {
        long start = System.currentTimeMillis();
        System.out.println("LOG: withdraw called with " + accountId + ", " + amount);

        realService.withdraw(accountId, amount); // delegate to the real object

        System.out.println("LOG: took " + (System.currentTimeMillis() - start) + " ms");
    }
}
