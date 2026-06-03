package com.re.btth3.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceLoggingAspect {
    private static final long SLOW_THRESHOLD_MS = 500L;

    @Around("within(com.re.btth3.service.InventoryService)")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long elapsed = System.currentTimeMillis() - start;
            String methodName = joinPoint.getSignature().getName();
            log.info("Ham {} chay mat {} ms", methodName, elapsed);
            if (elapsed > SLOW_THRESHOLD_MS) {
                log.warn("[Performance Alert] Ham {} qua cham ({} ms)", methodName, elapsed);
            }
        }
    }
}

