package org.example;

import org.example.advice.LoggingAfterReturningAdvice;
import org.example.advice.LoggingBeforeAdvice;
import org.example.advice.LoggingThrowsAdvice;
import org.example.advice.TimingInterceptor;
import org.example.banking.AccountService;
import org.example.banking.AccountServiceProxy;
import org.example.banking.AccountServiceImpl;
import org.example.config.AppConfig;
import org.example.inventory.InventoryService;
import org.example.inventory.InventoryServiceImpl;
import org.example.notification.LoggingHandler;
import org.example.notification.NotificationService;
import org.example.notification.NotificationServiceImpl;
import org.springframework.aop.framework.ProxyFactory;
import org.springframework.aop.support.DefaultPointcutAdvisor;
import org.springframework.aop.support.NameMatchMethodPointcut;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.lang.reflect.Proxy;

public class Main {

//    public static void main(String[] args) {
//        // 1. the proxy pattern: extra stuff lives in the proxy, business class untouched
//        System.out.println("--- 1. static proxy ---");
//        AccountService account = new AccountServiceProxy(new AccountServiceImpl());
//        account.withdraw("acc-1", 100.0);
//
//        System.out.println();
//
//        // 2. the proxy class is generated at runtime
//        System.out.println("--- 2. JDK dynamic proxy ---");
//        NotificationService notifications = (NotificationService) Proxy.newProxyInstance(
//                NotificationService.class.getClassLoader(),
//                new Class[]{NotificationService.class},
//                new LoggingHandler(new NotificationServiceImpl()));
//        notifications.sendEmail("yousry@example.com", "Your order shipped!");
//        notifications.sendSms("+20-100-000-0000", "OTP: 4242");
//
//        System.out.println();
//
//        // 3. all four advice types, the order you add them matters
//        System.out.println("--- 3. advice types + ProxyFactory ---");
//        ProxyFactory factory = new ProxyFactory(new InventoryServiceImpl());
//        factory.addAdvice(new LoggingBeforeAdvice());
//        factory.addAdvice(new LoggingAfterReturningAdvice());
//        factory.addAdvice(new TimingInterceptor());
//        factory.addAdvice(new LoggingThrowsAdvice());
//        InventoryService inventory = (InventoryService) factory.getProxy();
//
//        inventory.checkStock("SKU-1");
//        inventory.reserveStock("SKU-1", 10);
//        try {
//            inventory.reserveStock("SKU-2", 500); // qty > 100 -> throws
//        } catch (IllegalStateException e) {
//            System.out.println("caller caught: " + e.getMessage());
//        }
//
//        System.out.println();
//
//        // the BEFORE advice applies to reserveStock only
//        System.out.println("--- 4. NameMatchMethodPointcut ---");
//        NameMatchMethodPointcut pointcut = new NameMatchMethodPointcut();
//        pointcut.setMappedName("reserveStock");
//        ProxyFactory selective = new ProxyFactory(new InventoryServiceImpl());
//        selective.addAdvisor(new DefaultPointcutAdvisor(pointcut, new LoggingBeforeAdvice()));
//        InventoryService selectiveInventory = (InventoryService) selective.getProxy();
//
//        selectiveInventory.checkStock("SKU-1");      // no BEFORE line
//        selectiveInventory.reserveStock("SKU-1", 5); // BEFORE line
//
//        System.out.println();

        // 5. lab 2 in the container: the proxy is a bean other code could @Autowired
        System.out.println("--- 5. ProxyFactoryBean ---");
        try (AnnotationConfigApplicationContext ctx =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            InventoryService bean = ctx.getBean("inventoryService", InventoryService.class);
            System.out.println("bean is a JDK proxy: " + Proxy.isProxyClass(bean.getClass()));

            bean.checkStock("SKU-2");
            bean.reserveStock("SKU-2", 7);
            try {
                bean.reserveStock("SKU-1", 999);
            } catch (IllegalStateException e) {
                System.out.println("caller caught: " + e.getMessage());
            }
        }
    }
}
