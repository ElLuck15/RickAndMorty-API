package cl.ufro.isoft.rickmorty.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import cl.ufro.isoft.rickmorty.dto.CharacterSpecies;

@Component
public class RyMApiClient {
    private final RestClient restClient; 

    public RyMApiClient(@Value("${rickandmorty.base-url}")String baseUrl){
        this.restClient = RestClient.builder().baseUrl(baseUrl).build();
    }

    public CharacterSpecies obtenerEspecies(String identificador){
        return restClient.get()
        .uri("/character/?species={id}", identificador)
        .retrieve().body(CharacterSpecies.class);
    }
}
