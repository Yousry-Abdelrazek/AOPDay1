package org.example.notification;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;

// Lab 1: logs before + after, and times the call, all in one handler
public class LoggingHandler implements InvocationHandler {

    private final Object target;

    public LoggingHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        System.out.println("LOG: calling " + method.getName() + " args=" + Arrays.toString(args));

        long start = System.currentTimeMillis();
        Object result = method.invoke(target, args); // call the real method
        long took = System.currentTimeMillis() - start;

        System.out.println("LOG: " + method.getName() + " returned " + result);
        System.out.println("LOG: " + method.getName() + " took " + took + " ms");
        return result;
    }
}
