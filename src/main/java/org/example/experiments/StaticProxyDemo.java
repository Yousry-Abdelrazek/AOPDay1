package org.example.experiments;

import org.example.banking.AccountService;
import org.example.banking.AccountServiceImpl;
import org.example.banking.AccountServiceProxy;

// the caller has no idea a proxy is involved
public class StaticProxyDemo {

    public static void run() {
        System.out.println("--- 1. Proxy pattern: hand-written static proxy ---");
        AccountService service = new AccountServiceProxy(new AccountServiceImpl());
        service.withdraw("acc-1", 100.0);
    }
}
