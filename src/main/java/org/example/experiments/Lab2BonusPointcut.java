package org.example.experiments;

import org.example.advice.LoggingBeforeAdvice;
import org.example.inventory.InventoryService;
import org.example.inventory.InventoryServiceImpl;
import org.springframework.aop.Advisor;
import org.springframework.aop.framework.ProxyFactory;
import org.springframework.aop.support.DefaultPointcutAdvisor;
import org.springframework.aop.support.NameMatchMethodPointcut;

// bonus: advice only applies to reserveStock, not checkStock
public class Lab2BonusPointcut {

    public static void run() {
        System.out.println("--- 4. Bonus: NameMatchMethodPointcut ---");
        InventoryService target = new InventoryServiceImpl();

        NameMatchMethodPointcut pointcut = new NameMatchMethodPointcut();
        pointcut.setMappedName("reserveStock");

        // Advisor = Advice (what) + Pointcut (where)
        Advisor advisor = new DefaultPointcutAdvisor(pointcut, new LoggingBeforeAdvice());

        ProxyFactory factory = new ProxyFactory(target);
        factory.addAdvisor(advisor);

        InventoryService proxy = (InventoryService) factory.getProxy();

        proxy.checkStock("SKU-1");     // no BEFORE line - not matched
        proxy.reserveStock("SKU-1", 5); // BEFORE line present
    }
}
