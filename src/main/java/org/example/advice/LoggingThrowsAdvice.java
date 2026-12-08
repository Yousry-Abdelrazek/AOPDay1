package org.example.advice;

import org.springframework.aop.ThrowsAdvice;

import java.lang.reflect.Method;

// ThrowsAdvice is a marker interface - Spring finds afterThrowing by reflection.
// The exception still reaches the caller.
public class LoggingThrowsAdvice implements ThrowsAdvice {

    public void afterThrowing(Method method, Object[] args, Object target, Exception ex) {
        System.out.println("ERROR in " + method.getName() + ": " + ex.getMessage());
    }
}
