package tn.esprit.spring.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class ClasseAspect {

  //  @AfterThrowing("execution(* tn.esprit.spring.services.*.ajouterTicketsEtAffecterAEvenementEtInternaute(..))")
    public void advice1(){
        log.info("Le nombre de places restantes dépasse le nombre de tickets demandés");
    }
}
