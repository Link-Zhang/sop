package cn.sh.lz.aspect;

import cn.sh.lz.annotation.Delay;
import cn.sh.lz.config.DelayProperties;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.aop.support.AopUtils;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Aspect
@Component
public class DelayAspect {
    private final DelayProperties delayProperties;

    public DelayAspect(DelayProperties delayProperties) {
        this.delayProperties = delayProperties;
    }

    @Around("@annotation(cn.sh.lz.annotation.Delay) || @within(cn.sh.lz.annotation.Delay)")
    public Object apply(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        if (!delayProperties.isEnabled()) {
            return proceedingJoinPoint.proceed();
        }
        MethodSignature methodSignature = (MethodSignature) proceedingJoinPoint.getSignature();
        Method method = methodSignature.getMethod();
        Delay delay = method.getAnnotation(Delay.class);
        if (delay == null) {
            Class<?> targetClass = AopUtils.getTargetClass(proceedingJoinPoint.getTarget());
            delay = targetClass.getAnnotation(Delay.class);
        }
        long waitMillis = (delay != null && delay.value() >= 0) ? delay.value() : delayProperties.getTimeout();
        if (waitMillis > 0) {
            Thread.sleep(waitMillis);
        }
        return proceedingJoinPoint.proceed();
    }
}
