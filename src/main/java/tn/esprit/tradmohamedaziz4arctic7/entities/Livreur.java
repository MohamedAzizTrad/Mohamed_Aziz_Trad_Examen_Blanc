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
public class Livreur implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idLivreur;
    String nomLivreur;
    String prenomLivreur;

    @OneToMany(cascade = CascadeType.ALL, mappedBy="livreur")
    private Set<Colis> Coliss;

}

