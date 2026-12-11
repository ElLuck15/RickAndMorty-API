package cl.ufro.isoft.rickmorty.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import cl.ufro.isoft.rickmorty.client.RyMApiClient;
import cl.ufro.isoft.rickmorty.dto.EpisodeSummary;
import cl.ufro.isoft.rickmorty.dto.EpisodeSummary.RyMEpisodeApiResponse;
import cl.ufro.isoft.rickmorty.dto.CharacterSpecies;
import cl.ufro.isoft.rickmorty.dto.CharacterSpecies.PersonajeFrecuente;
import cl.ufro.isoft.rickmorty.dto.CharacterSpecies.RyMApiResponse.RyMCharacter;

@Service
public class RyMService {
    private final RyMApiClient apiClient;

    public RyMService(RyMApiClient apiClient){
        this.apiClient = apiClient;
    }

    public List<EpisodeSummary> getEpisodesBySeason(int season) {
        List<RyMEpisodeApiResponse.RyMEpisode> rawEpisodes = apiClient.getEpisodesBySeason(season);

        return rawEpisodes.stream()
                .map(ep -> new EpisodeSummary(
                        ep.getEpisode(),
                        ep.getName(),
                        ep.getAirDate(),
                        ep.getCharacters() != null ? ep.getCharacters().size() : 0
                ))
                .toList();
    }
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
import java.util.List;
import java.util.stream.Collector;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClient.Builder;

import cl.ufro.isoft.rickmorty.dto.PersonajePerdidoDTO;
import cl.ufro.isoft.rickmorty.dto.PersonajesDTO;
import cl.ufro.isoft.rickmorty.dto.PersonajesNDTO;;

@Service
public class RyMService {
    private final RestClient restClient;

    private final String urlPersonajes = "https://rickandmortyapi.com/api";

    public RyMService(Builder rcBuilder) {
        this.restClient = rcBuilder.baseUrl(urlPersonajes).build();
    }

    public List<PersonajePerdidoDTO> personajesPerdidoS() {
        PersonajesDTO personajes = restClient.get().uri("/character")
                .accept(MediaType.APPLICATION_JSON).retrieve()
                .body(PersonajesDTO.class);
        List<PersonajesNDTO> personajesDTOs = personajes.results()
                .stream().filter(x -> x.status().equals("unknown") && x.id()<101).toList();
        return personajesDTOs.stream()
                .map(x -> new PersonajePerdidoDTO(x.id(), x.name(),
                        x.gender(), x.location().name(),
                        x.episode().stream().count()))
                .toList();
    }

    /*
     * public PersonajePerdidoDTO miMetodo(int id) {
     * return restClient.get().uri("/posts/{id}", id)
     * .accept(MediaType.APPLICATION_JSON).retrieve().body(MiDTO.class);
     * }
     */
}
