package ma.project.tp18voiture.services;

import ma.project.tp18voiture.entities.Client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Client Feign pour communiquer avec le microservice de gestion des personnes
 */
@FeignClient(name="service-personnes")
public interface ClientService {
    
    @GetMapping(path="/api/client/{id}")
    Client clientById(@PathVariable Long id);
}
