package tn.esprit.autoloc.aspect;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.logging.Logger;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServiceTiming {

    private static final Logger LOGGER = Logger.getLogger(ServiceTiming.class.getName());
    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    @Around("execution(public * tn.esprit.autoloc.service..*.*(..))")
    public Object mesurer(ProceedingJoinPoint pjp) throws Throwable {

        String cible = pjp.getTarget().getClass().getSimpleName()
                + "." + pjp.getSignature().getName() + "()";

        LocalDateTime debut = LocalDateTime.now(ZoneId.systemDefault());
        long debutNano = System.nanoTime();

        LOGGER.info(() -> ">>> Début " + cible
                + " — heure début : " + debut.format(FORMAT));

        try {
            return pjp.proceed();
        } finally {
            long ms = (System.nanoTime() - debutNano) / 1_000_000;
            LocalDateTime fin = LocalDateTime.now(ZoneId.systemDefault());

            LOGGER.info(() -> "<<< Fin " + cible
                    + " — heure fin : " + fin.format(FORMAT)
                    + " — temps d'exécution : " + ms + " ms");
        }
    }
}