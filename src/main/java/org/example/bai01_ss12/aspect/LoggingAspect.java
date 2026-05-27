package org.example.bai01_ss12.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggingAspect {
    @Before("execution(* org.example.bai01_ss12.controller.*.*(..))")
    public void beforeController(JoinPoint joinPoint) {

        log.info("Method gọi: {}", joinPoint.getSignature().getName());

        log.info("Parameters: {}", Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(
            pointcut = "execution(* org.example.bai01_ss12.service..*.*(..))",
            returning = "result")
    public void afterReturningService(
            JoinPoint joinPoint,
            Object result) {

        log.info("Service Method: {}", joinPoint.getSignature().getName());

        log.info("Return Value: {}", result);
    }

    @Around("execution(* org.example.bookmanager.controller.*.*(..))")
    public Object measureExecutionTime(
            ProceedingJoinPoint joinPoint)
            throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        log.info(
                "Method {} executed in {} ms",
                joinPoint.getSignature().getName(),
                (end - start));

        return result;
    }
}
