package tn.esprit.tradmohamedaziz4arctic7.services;

import tn.esprit.tradmohamedaziz4arctic7.entities.Livreur;

import java.util.List;

public interface ILivreurService {

    Livreur addLivreur(Livreur livreur);
    Livreur retrieveLivreur(Long idLivreur);
    List<Livreur> retrieveAllLivreurs();

}
