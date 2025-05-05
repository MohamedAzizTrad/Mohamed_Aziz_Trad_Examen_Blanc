package tn.esprit.tradmohamedaziz4arctic7.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.util.Set;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level=AccessLevel.PRIVATE)
@Entity
public class Produit implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idProduit;
    String identifiant;
    Categorie categorieProd;

    @ManyToMany(mappedBy="produits", cascade = CascadeType.ALL)
    private Set<Colis> coliss;

}

