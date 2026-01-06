package ma.project.tp10gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.cloud.gateway.discovery.DiscoveryClientRouteDefinitionLocator;
import org.springframework.cloud.gateway.discovery.DiscoveryLocatorProperties;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

/**
 * Passerelle API (API Gateway)
 * Point d'entrée unique pour accéder aux microservices
 * Routage dynamique via Eureka Discovery
 */
@SpringBootApplication
public class Tp10GateWayApplication {

    public static void main(String[] args) {
        SpringApplication.run(Tp10GateWayApplication.class, args);
    }

    /**
     * Configuration du routage dynamique via Eureka
     * Permet d'équilibrer la charge entre plusieurs instances
     */
    @Bean
    DiscoveryClientRouteDefinitionLocator decouverteAutomatiqueServices(
            ReactiveDiscoveryClient discoveryClient, 
            DiscoveryLocatorProperties properties) {
        return new DiscoveryClientRouteDefinitionLocator(discoveryClient, properties);
    }

    /**
     * Définition manuelle des routes vers les microservices
     * Utilise lb:// pour l'équilibrage de charge côté client
     */
    @Bean
    RouteLocator configurerRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                // Routes vers le microservice de gestion des personnes
                .route("route-personnes-list", r -> r
                        .path("/api/clients/**")
                        .uri("lb://service-personnes"))
                
                .route("route-personne-detail", r -> r
                        .path("/api/client/**")
                        .uri("lb://service-personnes"))

                // Routes vers le microservice de gestion des véhicules
                .route("route-vehicules-all", r -> r
                        .path("/api/vehicules/**")
                        .uri("lb://service-automobiles"))
                
                .route("route-vehicules-by-owner", r -> r
                        .path("/api/vehicules/proprietaire/**")
                        .uri("lb://service-automobiles"))
                
                .build();
    }
}
