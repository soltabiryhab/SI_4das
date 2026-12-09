package tn.esprit.autoloc.aspect;

import java.util.logging.Logger;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServiceTiming {

    private static final Logger LOGGER = Logger.getLogger(ServiceTiming.class.getName());

    @Around("execution(public * tn.esprit.autoloc.service..*.*(..))")
    public Object mesurer(ProceedingJoinPoint pjp) throws Throwable {

        long debut = System.nanoTime();
        try {
            return pjp.proceed();
        } finally {
            long ms = (System.nanoTime() - debut) / 1_000_000;
            String cible = pjp.getTarget().getClass().getSimpleName()
                    + "." + pjp.getSignature().getName() + "()";
            LOGGER.info(() -> cible + " exécuté en " + ms + " ms");
        }
    }
}