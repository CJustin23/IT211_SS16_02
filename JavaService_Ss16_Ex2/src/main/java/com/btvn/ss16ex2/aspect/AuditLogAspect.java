package com.btvn.ss16ex2.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Aspect
@Component
public class AuditLogAspect {

    @After("execution(* com.btvn.ss16ex2.controller.EmployeeController.getAllEmployees(..))")
    public void logEmployeeAccess(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);

        System.out.printf("[AUDIT LOG] Tài khoản '%s' đã gọi hàm '%s' vào lúc %s%n",
                username, methodName, timestamp);
    }
}