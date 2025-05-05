package tn.esprit.tradmohamedaziz4arctic7.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.tradmohamedaziz4arctic7.entities.Client;


@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    Client findByNomClient(String nomClient);
}

