package io.hets.user_service.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Pointcut("execution(* io.hets.user_service.service.*.*(..))")
    public void serviceMethods() {
    }

    @Before("serviceMethods()")
    public void logBefore(JoinPoint joinPoint) {
        final String CLASS_NAME = joinPoint.getTarget().getClass().getSimpleName();
        final String METHOD_NAME = joinPoint.getSignature().getName();
        final Object[] METHOD_ARGUMENTS = joinPoint.getArgs();
        log.info(
                "[{}] Executing service method: {} with arguments: {}",
                CLASS_NAME, METHOD_NAME, METHOD_ARGUMENTS);
    }

    @AfterReturning(pointcut = "serviceMethods()", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        final String CLASS_NAME = joinPoint.getTarget().getClass().getSimpleName();
        final String METHOD_NAME = joinPoint.getSignature().getName();
        log.info(
                "[{}] Successfully executed service method: {}, Returned result: {}",
                CLASS_NAME,
                METHOD_NAME,
                result);
    }

}
