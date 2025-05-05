package tn.esprit.tradmohamedaziz4arctic7.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tradmohamedaziz4arctic7.entities.Categorie;
import tn.esprit.tradmohamedaziz4arctic7.entities.Client;

import tn.esprit.tradmohamedaziz4arctic7.services.IClientService;
import org.springframework.format.annotation.DateTimeFormat;


import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final IClientService clientService;

    @PostMapping("/ajouter")
    public Client ajouterClient(@RequestBody Client client) {
        return clientService.ajouterClient(client);
    }

    @GetMapping("/{id}")
    public Client getClient(@PathVariable Long id) {
        return clientService.retrieveClient(id);
    }

    @GetMapping
    public List<Client> getAllClients() {
        return clientService.retrieveAllClients();
    }

    @GetMapping("/search/{name}")
    public Client getClientByName(@PathVariable String name) {
        return clientService.findByName(name);
    }
    @GetMapping("/parCategorieEtDate")
    public List<Client> afficherClients(@RequestParam Categorie categorieProd,
                                        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateLivraison) {
        return clientService.afficherClients(categorieProd, dateLivraison);
    }

    @GetMapping("/montant/{refColis}")
    public float montantAPayerParClient(@PathVariable String refColis) {
        return clientService.montantAPayerParClient(refColis);
    }


    @GetMapping("/clientFidele")
    public Client clientFidele() {
        return clientService.clientFidele();
    }
}
