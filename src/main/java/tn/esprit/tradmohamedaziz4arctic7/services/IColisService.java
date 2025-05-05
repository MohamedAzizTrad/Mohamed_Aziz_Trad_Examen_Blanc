package tn.esprit.tradmohamedaziz4arctic7.services;

import tn.esprit.tradmohamedaziz4arctic7.entities.Colis;

import java.util.List;

public interface IColisService {
    Colis addColis(Colis colis);
    Colis retrieveColis(Long idColis);
    List<Colis> retrieveAllColis();

    void affecterProduitAuColis(Long idProduit, Long idColis);
}
