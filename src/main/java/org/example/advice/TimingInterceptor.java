package org.example.advice;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;

// around advice: wraps the whole call, try/finally = "runs no matter what"
public class TimingInterceptor implements MethodInterceptor {

    @Override
    public Object invoke(MethodInvocation invocation) throws Throwable {
        long start = System.currentTimeMillis();
        System.out.println("START: " + invocation.getMethod().getName());
        try {
            return invocation.proceed(); // calls the real method
        } finally {
            System.out.println("END: " + invocation.getMethod().getName()
                    + " took " + (System.currentTimeMillis() - start) + " ms");
        }
    }
}
