package tn.esprit.spring.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.spring.entities.Internaute;
import tn.esprit.spring.repositories.CategorieRepository;
import tn.esprit.spring.repositories.EvenementRepository;
import tn.esprit.spring.repositories.InternauteRespository;
import tn.esprit.spring.repositories.TicketRepository;

@Service
@AllArgsConstructor
public class ClasseService implements InterfaceService{
    // Instances Repositories
    InternauteRespository internauteRespository;
    EvenementRepository evenementRepository;
    CategorieRepository categorieRepository;
    TicketRepository ticketRepository;

    @Override
    public void testMethod() {
        System.err.println("L'injection fonctionne très très bien :)");
    }

    @Override
    public Internaute ajouterInternaute(Internaute internaute) {
        return internauteRespository.save(internaute);
    }
}
