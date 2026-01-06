package ma.project.tp18voiture.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité représentant un véhicule automobile
 */
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "automobiles")
public class Voiture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String marque;
    private String immatriculation;
    private String modele;
    private Integer annee;
    
    @Column(name = "proprietaire_id")
    private Long clientId;
    
    @Transient
    @ManyToOne
    private Client client;
}