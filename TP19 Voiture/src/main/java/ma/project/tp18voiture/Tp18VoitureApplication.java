package ma.project.tp18voiture;

import ma.project.tp18voiture.entities.Client;
import ma.project.tp18voiture.entities.Voiture;
import ma.project.tp18voiture.repositories.VoitureRepository;
import ma.project.tp18voiture.services.ClientService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

/**
 * Microservice de gestion des véhicules automobiles
 * Communique avec le service des personnes via OpenFeign
 */
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class Tp18VoitureApplication {

    public static void main(String[] args) {
        SpringApplication.run(Tp18VoitureApplication.class, args);
    }

    /**
     * Chargement des données de test dans la base H2
     */
    @Bean
    CommandLineRunner chargerVehicules(VoitureRepository voitureRepository, ClientService clientService) {
        return args -> {
            try {
                // Récupération des propriétaires depuis le microservice personnes
                Client proprietaire1 = clientService.clientById(1L);
                Client proprietaire2 = clientService.clientById(2L);
                Client proprietaire3 = clientService.clientById(3L);

                System.out.println("========================================");
                System.out.println("Chargement des véhicules en cours...");
                System.out.println("Propriétaire 1: " + proprietaire1.getPrenom() + " " + proprietaire1.getNom());
                System.out.println("Propriétaire 2: " + proprietaire2.getPrenom() + " " + proprietaire2.getNom());
                System.out.println("========================================");

                // Création des véhicules
                voitureRepository.save(new Voiture(null, "BMW", "AB-123-CD", "X5", 2022, 1L, proprietaire1));
                voitureRepository.save(new Voiture(null, "Mercedes", "EF-456-GH", "Classe C", 2021, 1L, proprietaire1));
                voitureRepository.save(new Voiture(null, "Audi", "IJ-789-KL", "A4", 2023, 2L, proprietaire2));
                voitureRepository.save(new Voiture(null, "Volkswagen", "MN-012-OP", "Golf", 2020, 3L, proprietaire3));

                System.out.println("Véhicules chargés avec succès!");
            } catch (Exception e) {
                System.err.println("ERREUR: Impossible de charger les véhicules.");
                System.err.println("Vérifiez que le microservice 'service-personnes' est actif.");
                e.printStackTrace();
            }
        };
    }
}