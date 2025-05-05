package tn.esprit.tradmohamedaziz4arctic7.services;


import tn.esprit.tradmohamedaziz4arctic7.entities.Produit;

import java.util.List;

public interface IProduitService {

    Produit addProduit(Produit produit);
    Produit retrieveProduit(Long idProduit);
    List<Produit> retrieveAllProduits();
    void testScheduling();
}


