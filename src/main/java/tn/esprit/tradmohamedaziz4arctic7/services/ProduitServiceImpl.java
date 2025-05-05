package tn.esprit.tradmohamedaziz4arctic7.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprit.tradmohamedaziz4arctic7.entities.Produit;
import tn.esprit.tradmohamedaziz4arctic7.repositories.ProduitRepository;

import java.util.List;

@AllArgsConstructor
@Slf4j
@Service
public class ProduitServiceImpl implements IProduitService {

    private ProduitRepository produitRepository;

    @Override
    public Produit addProduit(Produit produit) {
        return produitRepository.save(produit);
    }

    @Override
    public Produit retrieveProduit(Long idProduit) {
        return produitRepository.findById(idProduit).orElse(null);
    }




    @Override
    public List<Produit> retrieveAllProduits() {
        return produitRepository.findAll();
    }

    @Override
    public void testScheduling() {}
}
