package com.example.lessona.services;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Aspect
@Component
public class LoggingAspect {
    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Pointcut("execution(* com.example.lessona..*(..))") // התאם את החבילה לפי הצורך
    public void applicationPackagePointcut() {
        // חיתוך עבור כל המתודולוגיות בפרויקט
    }
    @Around("applicationPackagePointcut()")
    public Object aroundAdvice(ProceedingJoinPoint joinPoint) throws Throwable {
        // לוגיקה לפני המתודה
        logger.info("Before executing method: " + joinPoint.getSignature().getName());

        Object result;
        try {
            result = joinPoint.proceed(); // קריאה למתודה מהחבילה
        } catch (Throwable throwable) {
            // טיפול בשגיאות
            logger.error("Exception in method: " + joinPoint.getSignature().getName(), throwable);
            throw throwable; // זורק את השגיאה שוב
        }

        // לוגיקה אחרי המתודה
        logger.info("After executing method: " + joinPoint.getSignature().getName());
        return result; // מחזיר את תוצאת המתודה
    }
}
