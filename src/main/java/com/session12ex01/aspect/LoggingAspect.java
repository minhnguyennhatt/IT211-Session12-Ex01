package com.session12ex01.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    // Pointcut cho tất cả method trong controller
    @Pointcut("execution(* com.session12ex01.controller..*(..))")
    public void controllerMethods() {
    }

    // Pointcut cho tất cả method trong service
    @Pointcut("execution(* com.session12ex01.service..*(..))")
    public void serviceMethods() {
    }

    // Bước 1: @Before áp dụng cho tất cả method trong controller
    // Log tên method được gọi + danh sách tham số đầu vào
    @Before("controllerMethods()")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();

        System.out.println("========== @Before Controller ==========");
        System.out.println("Method được gọi: " + methodName);
        System.out.println("Tham số đầu vào: " + Arrays.toString(args));
        System.out.println("========================================");
    }

    // Bước 2: @AfterReturning áp dụng cho tất cả method trong service
    // Log tên method + kết quả trả về
    @AfterReturning(
            pointcut = "serviceMethods()",
            returning = "result"
    )
    public void logAfterReturningServiceMethod(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();

        System.out.println("========== @AfterReturning Service ==========");
        System.out.println("Method service: " + methodName);
        System.out.println("Kết quả trả về: " + result);
        System.out.println("=============================================");
    }

    // Bước 3: @Around áp dụng cho tất cả method trong controller
    // Đo thời gian thực thi và log ra console
    @Around("controllerMethods()")
    public Object logExecutionTimeControllerMethod(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = proceedingJoinPoint.proceed();

        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;

        String methodName = proceedingJoinPoint.getSignature().getName();

        System.out.println("========== @Around Controller ==========");
        System.out.println("Method: " + methodName);
        System.out.println("Thời gian thực thi: " + executionTime + " ms");
        System.out.println("========================================");

        return result;
    }
}