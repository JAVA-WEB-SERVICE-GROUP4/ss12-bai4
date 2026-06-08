package com.example.studentapi.aspect;

import com.example.studentapi.exception.StudentNotFoundException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.example.studentapi.controller..*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        logger.info(
                "[AOP BEFORE] Controller method called: {}, args={}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs())
        );
    }

    @AfterThrowing(
            pointcut = "execution(* com.example.studentapi.service..*(..))",
            throwing = "ex"
    )
    public void logServiceException(JoinPoint joinPoint, Throwable ex) {
        if (ex instanceof StudentNotFoundException) {
            logger.warn(
                    "[AOP AFTER THROWING] Service method: {}, exceptionMessage={}",
                    joinPoint.getSignature().getName(),
                    ex.getMessage()
            );
        } else {
            logger.error(
                    "[AOP AFTER THROWING] Service method: {}, unexpectedException={}",
                    joinPoint.getSignature().getName(),
                    ex.getMessage(),
                    ex
            );
        }
    }

    @Around("execution(* com.example.studentapi.controller..*(..))")
    public Object measureControllerExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        try {
            return joinPoint.proceed();
        } finally {
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;

            logger.info(
                    "[AOP AROUND] Controller method {} executed in {} ms",
                    joinPoint.getSignature().getName(),
                    duration
            );
        }
    }
}
