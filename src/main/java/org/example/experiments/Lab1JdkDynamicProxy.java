package org.example.experiments;

import org.example.notification.LoggingHandler;
import org.example.notification.NotificationService;
import org.example.notification.NotificationServiceImpl;

import java.lang.reflect.Proxy;

// Lab 1: the proxy class is generated at runtime
public class Lab1JdkDynamicProxy {

    public static void run() {
        System.out.println("--- 2. Lab 1: JDK dynamic proxy ---");
        NotificationService real = new NotificationServiceImpl();

        NotificationService proxy = (NotificationService) Proxy.newProxyInstance(
                NotificationService.class.getClassLoader(),
                new Class[]{NotificationService.class},
                new LoggingHandler(real)
        );

        proxy.sendEmail("yousry@example.com", "Your order shipped!");
        System.out.println();
        proxy.sendSms("+20-100-000-0000", "OTP: 4242");
    }
}
