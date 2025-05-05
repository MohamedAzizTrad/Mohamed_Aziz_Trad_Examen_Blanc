package tn.esprit.tradmohamedaziz4arctic7.services;

import tn.esprit.tradmohamedaziz4arctic7.entities.Categorie;
import tn.esprit.tradmohamedaziz4arctic7.entities.Client;

import java.time.LocalDate;
import java.util.List;

public interface IClientService {
    Client ajouterClient(Client client);
    Client retrieveClient(Long idClient);
    Client findByName(String name);
    List<Client> retrieveAllClients();
    void testScheduling();

    List<Client> afficherClients(Categorie categorieProd, LocalDate dateLivraison);

    float montantAPayerParClient(String refColis);

    Client clientFidele();
}
