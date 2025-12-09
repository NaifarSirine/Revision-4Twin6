package tn.esprit.spring.schedular;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
@Slf4j
public class ClasseSchedular {

    @Scheduled(fixedRate = 1500)
    //@Scheduled(cron = "*/15 * * * * *")
    public void sched() {
        log.info("3aslemaaaaaaaaaaaaa");
    }
}
