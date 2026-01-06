package ma.project.tp18client.controllers;

import ma.project.tp18client.entities.Client;
import ma.project.tp18client.repositories.ClientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

/**
 * Contrôleur REST pour la gestion des personnes
 */
@RestController
@RequestMapping("/api")
public class ClientController {
    
    @Autowired
    private ClientRepository clientRepository;

    /**
     * Récupère la liste complète des personnes
     */
    @GetMapping("/clients")
    public ResponseEntity<List<Client>> obtenirTous() {
        List<Client> clients = clientRepository.findAll();
        return ResponseEntity.ok(clients);
    }

    /**
     * Récupère une personne par son identifiant
     */
    @GetMapping("/client/{id}")
    public ResponseEntity<Client> obtenirParId(@PathVariable Long id) {
        return clientRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
    
    /**
     * Crée une nouvelle personne
     */
    @PostMapping("/clients")
    public ResponseEntity<Client> creer(@RequestBody Client client) {
        Client nouveauClient = clientRepository.save(client);
        return ResponseEntity.status(HttpStatus.CREATED).body(nouveauClient);
    }
}