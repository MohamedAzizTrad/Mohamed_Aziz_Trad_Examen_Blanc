package tn.esprit.tradmohamedaziz4arctic7.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tradmohamedaziz4arctic7.entities.Livreur;
import tn.esprit.tradmohamedaziz4arctic7.services.ILivreurService;

import java.util.List;

@RestController
@RequestMapping("/livreurs")
@RequiredArgsConstructor
public class LivreurController {

    private final ILivreurService livreurService;

    @PostMapping("/add")
    public Livreur addLivreur(@RequestBody Livreur livreur) {
        return livreurService.addLivreur(livreur);
    }

    @GetMapping("/{id}")
    public Livreur getLivreur(@PathVariable Long id) {
        return livreurService.retrieveLivreur(id);
    }

    @GetMapping
    public List<Livreur> getAll() {
        return livreurService.retrieveAllLivreurs();
    }


}
