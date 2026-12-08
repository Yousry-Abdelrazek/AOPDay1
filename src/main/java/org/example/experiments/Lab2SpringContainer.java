package org.example.experiments;

import org.example.config.AppConfig;
import org.example.inventory.InventoryService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.lang.reflect.Proxy;

// Lab 2 step 6: same setup, but the proxy is a container-managed bean
public class Lab2SpringContainer {

    public static void run() {
        System.out.println("--- 5. Lab 2 in the container: @Configuration + ProxyFactoryBean ---");
        try (AnnotationConfigApplicationContext ctx =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            InventoryService proxy = ctx.getBean("inventoryService", InventoryService.class);
            System.out.println("bean is a JDK proxy: " + Proxy.isProxyClass(proxy.getClass()));

            proxy.checkStock("SKU-2");
            proxy.reserveStock("SKU-2", 7);

            try {
                proxy.reserveStock("SKU-1", 999);
            } catch (IllegalStateException e) {
                System.out.println("caller caught: " + e.getMessage());
            }
        }
    }
}
