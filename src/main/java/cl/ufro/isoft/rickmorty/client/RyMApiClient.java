package cl.ufro.isoft.rickmorty.client;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import cl.ufro.isoft.rickmorty.dto.CharacterSpecies.RyMApiResponse;
import cl.ufro.isoft.rickmorty.dto.CharacterSpecies.RyMApiResponse.RyMCharacter;

@Component
public class RyMApiClient {
    private static final String species_URL = "https://rickandmortyapi.com/api/character/?species=";
    private final RestTemplate restTemplate;

    public RyMApiClient() {
        this.restTemplate = new RestTemplate();
    }

    public List<RyMCharacter> getAllCharactersBySpecies(String species) {
        List<RyMCharacter> allCharacters = new ArrayList<>();
        String nextUrl = species_URL + species;

        while (nextUrl != null) {
            RyMApiResponse response = restTemplate.getForObject(nextUrl, RyMApiResponse.class);
            if (response != null && response.getResults() != null) {
                allCharacters.addAll(response.getResults());
                nextUrl = (response.getInfo() != null) ? response.getInfo().getNext() : null;
            } else {
                nextUrl = null;
            }
        }

        return allCharacters;
    }
}
