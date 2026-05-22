package com.medisoft.bt04.aspect;


import com.medisoft.bt04.exception.ResourceNotFoundException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class ServiceExceptionLoggingAspect {
    private static final Logger auditLog = LoggerFactory.getLogger("AUDIT_LOG");

    @Pointcut("execution(* com.medisoft.bt04.service..*(..))")
    public void serviceLayer() {}

    @AfterThrowing(pointcut = "serviceLayer()", throwing = "ex")
    public void auditResourceNotFound(JoinPoint joinPoint, ResourceNotFoundException ex) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        String args = Arrays.toString(joinPoint.getArgs());

        auditLog.error(
                "[AUDIT] ResourceNotFoundException | Class: {} | Method: {} | Args: {} | Message: {}",
                className, methodName, args, ex.getMessage()
        );

    }

    @AfterThrowing(pointcut = "serviceLayer()", throwing = "ex")
    public void auditUnexpectedException(JoinPoint joinPoint, Exception ex) {
        if (ex instanceof ResourceNotFoundException) return; // Đã có advice riêng

        String className  = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        auditLog.error(
            "[AUDIT] UnexpectedException | Class: {} | Method: {} | ExceptionType: {} | Message: {}",
            className, methodName, ex.getClass().getSimpleName(), ex.getMessage()
        );
    }
}
