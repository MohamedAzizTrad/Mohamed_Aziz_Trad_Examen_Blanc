package tn.esprit.tradmohamedaziz4arctic7.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprit.tradmohamedaziz4arctic7.entities.Colis;
import tn.esprit.tradmohamedaziz4arctic7.entities.Produit;
import tn.esprit.tradmohamedaziz4arctic7.repositories.ColisRepository;
import tn.esprit.tradmohamedaziz4arctic7.repositories.ProduitRepository;

import java.util.List;

@AllArgsConstructor
@Slf4j
@Service
public class ColisServiceImpl implements IColisService {

    private ColisRepository colisRepository;
    private ProduitRepository produitRepository;

    @Override
    public Colis addColis(Colis colis) {
        return colisRepository.save(colis);
    }

    @Override
    public Colis retrieveColis(Long idColis) {
        return colisRepository.findById(idColis).orElse(null);
    }

    @Override
    public List<Colis> retrieveAllColis() {
        return colisRepository.findAll();
    }




    @Override
    public void affecterProduitAuColis(Long idProduit, Long idColis) {
        Colis colis = colisRepository.findById(idColis).orElse(null);
        Produit produit = produitRepository.findById(idProduit).orElse(null);
        if (colis != null && produit != null) {
            colis.getProduits().add(produit);
            colisRepository.save(colis);
        }
    }
}
