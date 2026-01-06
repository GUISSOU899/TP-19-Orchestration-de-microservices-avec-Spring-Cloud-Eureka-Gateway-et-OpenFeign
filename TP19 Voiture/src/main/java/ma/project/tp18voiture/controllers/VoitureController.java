package ma.project.tp18voiture.controllers;

import ma.project.tp18voiture.entities.Client;
import ma.project.tp18voiture.entities.Voiture;
import ma.project.tp18voiture.repositories.VoitureRepository;
import ma.project.tp18voiture.services.ClientService;
import ma.project.tp18voiture.services.VoitureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.List;

/**
 * Contrôleur REST pour la gestion des véhicules automobiles
 */
@RestController
@RequestMapping("/api")
public class VoitureController {

    @Autowired
    private VoitureRepository voitureRepository;

    @Autowired
    private VoitureService voitureService;
    
    @Autowired
    private ClientService clientService;

    /**
     * Récupère la liste complète des véhicules
     */
    @GetMapping(value = "/vehicules", produces = {"application/json"})
    public ResponseEntity<List<Voiture>> obtenirTousLesVehicules() {
        try {
            List<Voiture> vehicules = voitureRepository.findAll();
            return ResponseEntity.ok(vehicules);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(null);
        }
    }

    /**
     * Récupère un véhicule par son identifiant avec les infos du propriétaire
     */
    @GetMapping("/vehicules/{id}")
    public ResponseEntity<Voiture> obtenirVehiculeParId(@PathVariable Long id) {
        try {
            Voiture vehicule = voitureRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Véhicule non trouvé"));

            // Récupération des informations du propriétaire
            Client proprietaire = clientService.clientById(vehicule.getClientId());
            vehicule.setClient(proprietaire);

            return ResponseEntity.ok(vehicule);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    /**
     * Récupère tous les véhicules d'un propriétaire spécifique
     */
    @GetMapping("/vehicules/proprietaire/{proprietaireId}")
    public ResponseEntity<List<Voiture>> obtenirVehiculesParProprietaire(@PathVariable Long proprietaireId) {
        try {
            Client proprietaire = clientService.clientById(proprietaireId);
            if (proprietaire == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
            
            List<Voiture> vehicules = voitureRepository.findByClientId(proprietaireId);
            return ResponseEntity.ok(vehicules);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Enregistre un nouveau véhicule pour un propriétaire donné
     */
    @PostMapping("/vehicules/proprietaire/{proprietaireId}")
    public ResponseEntity<Voiture> creerVehicule(@PathVariable Long proprietaireId, @RequestBody Voiture vehicule) {
        try {
            Client proprietaire = clientService.clientById(proprietaireId);

            if (proprietaire == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
            
            vehicule.setClient(proprietaire);
            vehicule.setClientId(proprietaireId);
            Voiture vehiculeSauvegarde = voitureService.enregistrerVoiture(vehicule);
            
            return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeSauvegarde);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Met à jour les informations d'un véhicule existant
     */
    @PutMapping("/vehicules/{id}")
    public ResponseEntity<Voiture> modifierVehicule(@PathVariable Long id, @RequestBody Voiture vehiculeModifie) {
        try {
            Voiture vehiculeExistant = voitureRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Véhicule non trouvé"));

            // Mise à jour des champs modifiables
            if (vehiculeModifie.getImmatriculation() != null && !vehiculeModifie.getImmatriculation().isEmpty()) {
                vehiculeExistant.setImmatriculation(vehiculeModifie.getImmatriculation());
            }
            if (vehiculeModifie.getMarque() != null && !vehiculeModifie.getMarque().isEmpty()) {
                vehiculeExistant.setMarque(vehiculeModifie.getMarque());
            }
            if (vehiculeModifie.getModele() != null && !vehiculeModifie.getModele().isEmpty()) {
                vehiculeExistant.setModele(vehiculeModifie.getModele());
            }
            if (vehiculeModifie.getAnnee() != null) {
                vehiculeExistant.setAnnee(vehiculeModifie.getAnnee());
            }

            Voiture vehiculeSauvegarde = voitureRepository.save(vehiculeExistant);
            return ResponseEntity.ok(vehiculeSauvegarde);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Supprime un véhicule par son identifiant
     */
    @DeleteMapping("/vehicules/{id}")
    public ResponseEntity<Void> supprimerVehicule(@PathVariable Long id) {
        try {
            if (!voitureRepository.existsById(id)) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
            voitureRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}