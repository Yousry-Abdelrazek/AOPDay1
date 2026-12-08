package org.example.config;

import org.example.advice.LoggingAfterReturningAdvice;
import org.example.advice.LoggingBeforeAdvice;
import org.example.advice.LoggingThrowsAdvice;
import org.example.advice.TimingInterceptor;
import org.example.inventory.InventoryService;
import org.example.inventory.InventoryServiceImpl;
import org.springframework.aop.framework.ProxyFactoryBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public InventoryServiceImpl inventoryServiceTarget() {
        return new InventoryServiceImpl();
    }

    @Bean
    public LoggingBeforeAdvice loggingBeforeAdvice() {
        return new LoggingBeforeAdvice();
    }

    @Bean
    public LoggingAfterReturningAdvice loggingAfterReturningAdvice() {
        return new LoggingAfterReturningAdvice();
    }

    @Bean
    public LoggingThrowsAdvice loggingThrowsAdvice() {
        return new LoggingThrowsAdvice();
    }

    @Bean
    public TimingInterceptor timingInterceptor() {
        return new TimingInterceptor();
    }

    // the container-managed proxy - other beans @Autowired InventoryService
    // and get the proxy, not the target
    @Bean
    public ProxyFactoryBean inventoryService() {
        ProxyFactoryBean factory = new ProxyFactoryBean();
        factory.setTarget(inventoryServiceTarget());
        factory.setInterceptorNames(
                "loggingBeforeAdvice",
                "loggingAfterReturningAdvice",
                "timingInterceptor",
                "loggingThrowsAdvice"
        );
        return factory;
    }
}
