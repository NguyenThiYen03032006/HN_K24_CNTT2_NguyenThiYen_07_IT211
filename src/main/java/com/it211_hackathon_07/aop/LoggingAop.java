package com.it211_hackathon_07.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
@Order(1)
public class LoggingAop {
    @Before("execution(* com.it211_hackathon_07.service.impl.*.*(..))")
    public void loggingBeforeCallMethod(JoinPoint joinPoint){
        log.info("Phuong thuc {} duoc goi", joinPoint.getSignature().getName());
    }
}
