package io.hets.user_service.aspect;

import java.util.concurrent.TimeUnit;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Aspect
@Component
@Slf4j
public class ExecutionTimeAspect {

    @Pointcut("execution(* io.hets.user_service.controller.*.*(..))")
    public void controllerMethods() {
    }

    @Around("controllerMethods()")
    public Object measureExecutionTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        final long start = System.nanoTime();

        try {
            return proceedingJoinPoint.proceed();
        } finally {
            final long end = System.nanoTime();
            final long elapsedNs = end - start;
            long elapsedMs = TimeUnit.NANOSECONDS.toMillis(elapsedNs);

            final String CLASS_NAME = proceedingJoinPoint.getTarget().getClass().getSimpleName();
            final String METHOD_NAME = proceedingJoinPoint.getSignature().getName();

            log.info("[{}] Controller method: {} executed in {}ms", CLASS_NAME, METHOD_NAME, elapsedMs);
        }
    }
}
