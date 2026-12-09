package tn.esprit.autoloc.aspect;

import java.util.logging.Logger;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.aop.framework.AopProxyUtils;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class RepositoryLogging {

    private static final Logger LOGGER = Logger.getLogger(RepositoryLogging.class.getName());

    // toutes les méthodes publiques des dépôts Spring Data (héritées ou déclarées)
    @Around("execution(public * org.springframework.data.repository.Repository+.*(..))")
    public Object logExecution(ProceedingJoinPoint pjp) throws Throwable {

        String cible = repositoryName(pjp) + "." + pjp.getSignature().getName() + "()";

        LOGGER.info(() -> "Début " + cible);
        try {
            return pjp.proceed();
        } finally {
            LOGGER.info(() -> "Fin " + cible);
        }
    }

    private String repositoryName(ProceedingJoinPoint pjp) {
        for (Class<?> i : AopProxyUtils.proxiedUserInterfaces(pjp.getThis())) {
            if (i.getName().startsWith("tn.esprit.autoloc.repository")) {
                return i.getSimpleName();
            }
        }
        return pjp.getSignature().getDeclaringType().getSimpleName();
    }
}