package tn.esprit.tradmohamedaziz4arctic7.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.Date;

import java.io.Serializable;
import java.util.Set;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level=AccessLevel.PRIVATE)
@Entity
public class Colis implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idColis;
    String referanceColis;
    Float prixCommande;
    LocalDate dateLivraison;
    Etat etatColis;

    @ManyToOne
    Client client;

    @ManyToMany(cascade = CascadeType.ALL)
    private Set<Produit> produits;

    @ManyToOne
    Livreur livreur;



}

