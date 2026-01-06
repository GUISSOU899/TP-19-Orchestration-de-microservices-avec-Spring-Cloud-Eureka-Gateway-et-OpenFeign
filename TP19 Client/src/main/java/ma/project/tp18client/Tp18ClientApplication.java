package ma.project.tp18client;

import ma.project.tp18client.entities.Client;
import ma.project.tp18client.repositories.ClientRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

/**
 * Microservice de gestion des personnes
 * S'enregistre auprès du serveur Eureka pour la découverte de services
 */
@SpringBootApplication
@EnableDiscoveryClient
public class Tp18ClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(Tp18ClientApplication.class, args);
    }

    /**
     * Initialisation de la base de données avec des données de test
     */
    @Bean
    CommandLineRunner chargerDonnees(ClientRepository clientRepository) {
        return args -> {
            clientRepository.save(new Client(null, "Martin", "Sophie", 28, "sophie.martin@example.com"));
            clientRepository.save(new Client(null, "Dubois", "Pierre", 35, "pierre.dubois@example.com"));
            clientRepository.save(new Client(null, "Leroy", "Marie", 31, "marie.leroy@example.com"));
            clientRepository.save(new Client(null, "Bernard", "Jean", 42, "jean.bernard@example.com"));
        };
    }
}
