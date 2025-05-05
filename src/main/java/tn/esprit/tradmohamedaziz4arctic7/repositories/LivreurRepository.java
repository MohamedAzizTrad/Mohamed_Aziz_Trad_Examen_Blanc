package tn.esprit.tradmohamedaziz4arctic7.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.tradmohamedaziz4arctic7.entities.Livreur;
import tn.esprit.tradmohamedaziz4arctic7.entities.Produit;


@Repository
public interface LivreurRepository extends JpaRepository<Livreur, Long> {

}
