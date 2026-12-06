package tn.esprit.autolocapi.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around("execution(* tn.esprit.autolocapi.service.*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.currentTimeMillis();

        Object resultat = joinPoint.proceed();

        long duree = System.currentTimeMillis() - debut;
        String methodName = joinPoint.getSignature().getName();
        log.info("Methode " + methodName + " executee en " + duree + " ms");

        if (duree > 1000) {
            log.warn("ATTENTION : la methode " + methodName + " depasse 1000 ms");
        }

        return resultat;
    }
}