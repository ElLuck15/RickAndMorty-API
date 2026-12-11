package cl.ufro.isoft.rickmorty.services;

import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import cl.ufro.isoft.rickmorty.client.RyMApiClient;
import cl.ufro.isoft.rickmorty.dto.CharacterSpecies;
import cl.ufro.isoft.rickmorty.dto.CharacterSpecies.PersonajeFrecuente;
import cl.ufro.isoft.rickmorty.dto.CharacterSpecies.RyMApiResponse.RyMCharacter;

@Service
public class RyMService {
    private final RyMApiClient apiClient;

    public RyMService(RyMApiClient apiClient){
        this.apiClient = apiClient;
    }

    public CharacterSpecies getSpeciesStats(String species) {
        List<RyMCharacter> characters = apiClient.getAllCharactersBySpecies(species);

        int total = characters.size();

        RyMCharacter mostFrequent = characters.stream()
                .max(Comparator.comparingInt(c -> c.getEpisode() != null ? c.getEpisode().size() : 0))
                .orElse(null);

        PersonajeFrecuente frecuenteDto = null;
        if (mostFrequent != null) {
            int episodeCount = mostFrequent.getEpisode() != null ? mostFrequent.getEpisode().size() : 0;
            frecuenteDto = new PersonajeFrecuente(
                    mostFrequent.getId(),
                    mostFrequent.getName(),
                    episodeCount
            );
        }

        return new CharacterSpecies(species, total, frecuenteDto);
    }
}
