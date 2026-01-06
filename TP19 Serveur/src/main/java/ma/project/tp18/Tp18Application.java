package ma.project.tp18;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Serveur de découverte de services Eureka
 * Ce serveur centralise l'enregistrement et la localisation des microservices
 */
@SpringBootApplication
@EnableEurekaServer
public class Tp18Application {

    public static void main(String[] args) {
        SpringApplication.run(Tp18Application.class, args);
    }
}
