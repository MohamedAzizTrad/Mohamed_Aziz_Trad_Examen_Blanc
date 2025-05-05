package tn.esprit.tradmohamedaziz4arctic7.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Aspect
public class LoggingAspect {
    @After("execution(* ajouterClient(..))")
    public void logAjoutClient() {
        System.out.println("Bienvenue");
    }
}
