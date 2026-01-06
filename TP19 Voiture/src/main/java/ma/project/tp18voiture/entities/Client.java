package ma.project.tp18voiture.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Représentation d'une personne (DTO) pour la communication inter-services
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Client {
    private Long id;
    private String nom;
    private String prenom;
    private Integer age;
    private String email;
}
