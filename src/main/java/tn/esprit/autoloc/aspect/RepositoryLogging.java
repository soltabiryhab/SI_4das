package tn.esprit.autoloc.aspect;

import java.util.logging.Level;
import java.util.logging.Logger;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.aop.framework.AopProxyUtils;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class RepositoryLogging {

    private static final Logger LOGGER =
            Logger.getLogger(RepositoryLogging.class.getName());

    @Before("execution(public * org.springframework.data.repository.Repository+.*(..))")
    public void logBefore(JoinPoint jp) {

        String cible = repositoryName(jp)
                + "." + jp.getSignature().getName() + "()";

        LOGGER.log(Level.INFO, "Debut {0}", cible);
    }

    @AfterReturning("execution(public * org.springframework.data.repository.Repository+.*(..))")
    public void logAfter(JoinPoint jp) {

        String cible = repositoryName(jp)
                + "." + jp.getSignature().getName() + "()";

        LOGGER.log(Level.INFO, "Fin {0}", cible);
    }

    private String repositoryName(JoinPoint jp) {

        for (Class<?> i : AopProxyUtils.proxiedUserInterfaces(jp.getThis())) {

            if (i.getName().startsWith("tn.esprit.autoloc.repository")) {
                return i.getSimpleName();
            }
        }

        return jp.getSignature().getDeclaringType().getSimpleName();
    }
}