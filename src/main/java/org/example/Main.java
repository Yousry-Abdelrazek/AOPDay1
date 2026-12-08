package org.example;

import org.example.experiments.Lab1JdkDynamicProxy;
import org.example.experiments.Lab2AdviceTypes;
import org.example.experiments.Lab2BonusPointcut;
import org.example.experiments.Lab2SpringContainer;
import org.example.experiments.StaticProxyDemo;

public class Main {

    public static void main(String[] args) {
        StaticProxyDemo.run();        // 1. proxy pattern
        System.out.println();

        Lab1JdkDynamicProxy.run();    // 2. JDK dynamic proxy
        System.out.println();

        Lab2AdviceTypes.run();        // 3. advice types + ProxyFactory
        System.out.println();

        Lab2BonusPointcut.run();      // 4. pointcut bonus
        System.out.println();

        Lab2SpringContainer.run();    // 5. ProxyFactoryBean
    }
}
