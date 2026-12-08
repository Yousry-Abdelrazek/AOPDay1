package org.example.advice;

import org.springframework.aop.AfterReturningAdvice;

import java.lang.reflect.Method;

// runs only after a normal return (null for void methods), never on exception
public class LoggingAfterReturningAdvice implements AfterReturningAdvice {

    @Override
    public void afterReturning(Object returnValue, Method method, Object[] args, Object target) {
        System.out.println("SUCCESS: " + method.getName() + " returned " + returnValue);
    }
}
