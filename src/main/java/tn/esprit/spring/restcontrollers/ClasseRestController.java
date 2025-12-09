package tn.esprit.spring.restcontrollers;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.spring.entities.Internaute;
import tn.esprit.spring.services.InterfaceService;

@RestController
@AllArgsConstructor
public class ClasseRestController {
    InterfaceService interfaceService;

    @GetMapping("/")
    public void testMethod() {
        interfaceService.testMethod();
    }

    @PostMapping("ajouterInternaute")
    public Internaute ajouterInternaute(@RequestBody Internaute internaute) {
        return interfaceService.ajouterInternaute(internaute);
    }

}
