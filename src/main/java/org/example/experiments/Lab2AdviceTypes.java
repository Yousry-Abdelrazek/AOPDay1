package org.example.experiments;

import org.example.advice.LoggingAfterReturningAdvice;
import org.example.advice.LoggingBeforeAdvice;
import org.example.advice.LoggingThrowsAdvice;
import org.example.advice.TimingInterceptor;
import org.example.inventory.InventoryService;
import org.example.inventory.InventoryServiceImpl;
import org.springframework.aop.framework.ProxyFactory;

// Lab 2: all four advice types on one proxy, the order you add them matters
public class Lab2AdviceTypes {

    public static void run() {
        System.out.println("--- 3. Lab 2: advice types + ProxyFactory ---");
        InventoryService target = new InventoryServiceImpl();

        ProxyFactory factory = new ProxyFactory(target);
        factory.addAdvice(new LoggingBeforeAdvice());
        factory.addAdvice(new LoggingAfterReturningAdvice());
        factory.addAdvice(new TimingInterceptor());
        factory.addAdvice(new LoggingThrowsAdvice());

        InventoryService proxy = (InventoryService) factory.getProxy();

        // success path
        int stock = proxy.checkStock("SKU-1");
        proxy.reserveStock("SKU-1", 10);
        System.out.println("stock now: " + stock + " (reserved 10)\n");

        // exception path
        try {
            proxy.reserveStock("SKU-2", 500); // qty > 100 -> IllegalStateException
        } catch (IllegalStateException e) {
            System.out.println("caller caught: " + e.getMessage());
        }
    }
}
