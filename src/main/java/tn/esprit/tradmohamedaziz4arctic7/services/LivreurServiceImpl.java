package tn.esprit.tradmohamedaziz4arctic7.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprit.tradmohamedaziz4arctic7.entities.Livreur;
import tn.esprit.tradmohamedaziz4arctic7.repositories.LivreurRepository;

import java.util.List;

@AllArgsConstructor
@Slf4j
@Service
public class LivreurServiceImpl implements ILivreurService {

    private LivreurRepository livreurRepository;

    @Override
    public Livreur addLivreur(Livreur livreur) {
        return livreurRepository.save(livreur);
    }

    @Override
    public Livreur retrieveLivreur(Long idLivreur) {
        return livreurRepository.findById(idLivreur).orElse(null);
    }

    @Override
    public List<Livreur> retrieveAllLivreurs() {
        return livreurRepository.findAll();
    }




}
