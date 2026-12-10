package tn.esprit.autoloc.autolocapi.aspect;

import java.util.concurrent.TimeUnit;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
@Slf4j
public class ServiceLoggingAspect {

    @Pointcut("execution(public * tn.esprit.autoloc.autolocapi.service..*.*(..))")
    private void methodesService() {
    }

    @Before("methodesService()")
    public void avantAppel(JoinPoint appel) {
        log.info("[@Before] Appel de {}", appel.getSignature().toShortString());
    }

    @Around("methodesService()")
    public Object mesurerDuree(ProceedingJoinPoint appel) throws Throwable {
        long debut = System.nanoTime();
        try {
            return appel.proceed();
        } finally {
            long duree = TimeUnit.NANOSECONDS.toMicros(System.nanoTime() - debut);
            log.info("[@Around] {} a pris {} microsecondes", appel.getSignature().toShortString(), duree);
        }
    }

    @AfterReturning("methodesService()")
    public void apresSucces(JoinPoint appel) {
        log.info("[@AfterReturning] {} a réussi", appel.getSignature().toShortString());
    }

    @AfterThrowing(pointcut = "methodesService()", throwing = "erreur")
    public void apresErreur(JoinPoint appel, Throwable erreur) {
        log.warn("[@AfterThrowing] {} a levé {}",
                appel.getSignature().toShortString(), erreur.getClass().getSimpleName());
    }

    @After("methodesService()")
    public void apresAppel(JoinPoint appel) {
        log.info("[@After] Fin de {}", appel.getSignature().toShortString());
    }
}
