package tn.esprit.tradmohamedaziz4arctic7.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tradmohamedaziz4arctic7.entities.Produit;
import tn.esprit.tradmohamedaziz4arctic7.services.IProduitService;

import java.util.List;

@RestController
@RequestMapping("/produits")
@RequiredArgsConstructor
public class ProduitController {

    private final IProduitService produitService;

    @PostMapping("/add")
    public Produit addProduit(@RequestBody Produit produit) {
        return produitService.addProduit(produit);
    }

    @GetMapping("/{id}")
    public Produit getProduit(@PathVariable Long id) {
        return produitService.retrieveProduit(id);
    }

    @GetMapping
    public List<Produit> getAll() {
        return produitService.retrieveAllProduits();
    }


}
