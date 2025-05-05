package tn.esprit.tradmohamedaziz4arctic7.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tradmohamedaziz4arctic7.entities.Colis;
import tn.esprit.tradmohamedaziz4arctic7.repositories.ColisRepository;
import tn.esprit.tradmohamedaziz4arctic7.services.IColisService;

import java.util.List;

@RestController
@RequestMapping("/colis")
@RequiredArgsConstructor
public class ColisController {

    private final IColisService colisService;

    @PostMapping("/add")
    public Colis addColis(@RequestBody Colis colis) {
        return colisService.addColis(colis);
    }

    @GetMapping("/{id}")
    public Colis getColis(@PathVariable Long id) {
        return colisService.retrieveColis(id);
    }

    @GetMapping
    public List<Colis> getAll() {
        return colisService.retrieveAllColis();
    }



    @PutMapping("/{idColis}/produit/{idProduit}")
    public void affecterProduit(@PathVariable Long idColis, @PathVariable Long idProduit) {
        colisService.affecterProduitAuColis(idProduit, idColis);
    }

    /*
    @Scheduled(fixedRate = 20000)
    public void mettreAJourEtAfficherColis() {
        List<Colis> colisEnAttente = ColisRepository.findByEtatColisAndLivreurNotNull(EtatColis.EN_ATTENTE);
        colisEnAttente.forEach(c -> {
            c.setEtatColis(EtatColis.EN_COURS);
            ColisRepository.save(c);
        });
        ColisRepository.getAll().forEach(System.out::println);
    }*/
}
