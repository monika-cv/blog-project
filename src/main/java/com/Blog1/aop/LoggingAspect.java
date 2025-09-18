package com.Blog1.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    @Pointcut("within(com.Blog1..controller..*) || within(com.Blog1..Service..*)")
    public void appLayer() {}

    @Around("appLayer()")
    public Object logExecution(ProceedingJoinPoint pjp) throws Throwable {
        String method = pjp.getSignature().toShortString();
        Object[] args = pjp.getArgs();
        log.info("Enter: {} args={}", method, args);
        long start = System.currentTimeMillis();
        try {
            Object result = pjp.proceed();
            long time = System.currentTimeMillis() - start;
            log.info("Exit: {} result={} time={}ms", method, result, time);
            return result;
        } catch (Throwable ex) {
            long time = System.currentTimeMillis() - start;
            log.error("Exception in {} after {}ms : {}", method, time, ex.getMessage(), ex);
            throw ex;
        }
    }
}
