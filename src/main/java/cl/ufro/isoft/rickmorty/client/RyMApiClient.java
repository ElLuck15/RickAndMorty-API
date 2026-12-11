package cl.ufro.isoft.rickmorty.client;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import cl.ufro.isoft.rickmorty.dto.CharacterSpecies.RyMApiResponse;
import cl.ufro.isoft.rickmorty.dto.CharacterSpecies.RyMApiResponse.RyMCharacter;
import cl.ufro.isoft.rickmorty.dto.EpisodeSummary.RyMEpisodeApiResponse;

@Component
public class RyMApiClient {
    private static final String EPISODE_BASE_URL = "https://rickandmortyapi.com/api/episode/?episode=";
    private static final String SPECIES_URL = "https://rickandmortyapi.com/api/character/?species=";
    private final RestTemplate restTemplate;

    public RyMApiClient() {
        this.restTemplate = new RestTemplate();
    }

    public List<RyMEpisodeApiResponse.RyMEpisode> getEpisodesBySeason(int season) {
        String seasonCode = String.format("S%02d", season);
        List<RyMEpisodeApiResponse.RyMEpisode> allEpisodes = new ArrayList<>();
        String nextUrl = EPISODE_BASE_URL + seasonCode;

        while (nextUrl != null) {
            RyMEpisodeApiResponse response = restTemplate.getForObject(nextUrl, RyMEpisodeApiResponse.class);
            if (response != null && response.getResults() != null) {
                allEpisodes.addAll(response.getResults());
                nextUrl = (response.getInfo() != null) ? response.getInfo().getNext() : null;
            } else {
                nextUrl = null;
            }
        }

        return allEpisodes;
    }

    public List<RyMCharacter> getAllCharactersBySpecies(String species) {
        List<RyMCharacter> allCharacters = new ArrayList<>();
        String nextUrl = SPECIES_URL + species;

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
