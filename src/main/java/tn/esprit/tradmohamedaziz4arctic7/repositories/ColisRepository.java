package tn.esprit.tradmohamedaziz4arctic7.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.tradmohamedaziz4arctic7.entities.Colis;
import tn.esprit.tradmohamedaziz4arctic7.entities.Produit;

@Repository
public interface ColisRepository extends JpaRepository<Colis, Long> {
    Colis findByReferanceColis(String referanceColis);
}
