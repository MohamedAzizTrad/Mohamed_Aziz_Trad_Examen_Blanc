package tn.esprit.tradmohamedaziz4arctic7.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import tn.esprit.tradmohamedaziz4arctic7.entities.Categorie;
import tn.esprit.tradmohamedaziz4arctic7.entities.Client;
import tn.esprit.tradmohamedaziz4arctic7.entities.Colis;
import tn.esprit.tradmohamedaziz4arctic7.entities.Etat;
import tn.esprit.tradmohamedaziz4arctic7.repositories.ClientRepository;
import tn.esprit.tradmohamedaziz4arctic7.repositories.ColisRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@AllArgsConstructor
@Slf4j
@Service
public class ClientServiceImpl implements IClientService {
    @Autowired
    private ColisRepository colisRepository;

    private ClientRepository clientRepository;

    @Override
    public Client ajouterClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client retrieveClient(Long idClient) {
        return clientRepository.findById(idClient).orElse(null);
    }

    @Override
    public Client findByName(String nomClient) {
        return clientRepository.findByNomClient(nomClient);
    }

    @Override
    public List<Client> retrieveAllClients() {
        return clientRepository.findAll();
    }

    @Override
    public void testScheduling() {

    }
    @Override
    public List<Client> afficherClients(Categorie categorieProd, LocalDate dateLivraison) {
        return clientRepository.findAll().stream()
                .filter(client -> client.getColiss().stream()
                        .anyMatch(colis -> colis.getProduits().stream()
                                .anyMatch(p -> p.getCategorieProd() == categorieProd)
                                && colis.getDateLivraison().isAfter(dateLivraison)))
                .toList();
    }
    @Override
    public float montantAPayerParClient(String referenceColis) {
        Colis colis = colisRepository.findByReferanceColis(referenceColis);
        float total = colis.getPrixCommande();
        if (total < 100) {
            total += 8;
        }
        return total;
    }

    @Override
    public Client clientFidele() {
        return clientRepository.findAll().stream()
                .collect(Collectors.toMap(
                        client -> client,
                        client -> (int) client.getColiss().stream()
                                .filter(c -> c.getEtatColis() != Etat.ANNULE)
                                .count()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }
}