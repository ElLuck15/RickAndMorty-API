package cl.ufro.isoft.rickmorty.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClient.Builder;
import org.springframework.web.server.ResponseStatusException;

import cl.ufro.isoft.rickmorty.client.RyMApiClient;
import cl.ufro.isoft.rickmorty.dto.CensoDTO;
import cl.ufro.isoft.rickmorty.dto.CharacterSpecies;
import cl.ufro.isoft.rickmorty.dto.CharacterSpecies.PersonajeFrecuente;
import cl.ufro.isoft.rickmorty.dto.CharacterSpecies.RyMApiResponse.RyMCharacter;
import cl.ufro.isoft.rickmorty.dto.EpisodeSummary;
import cl.ufro.isoft.rickmorty.dto.EpisodeSummary.RyMEpisodeApiResponse;
import cl.ufro.isoft.rickmorty.dto.EstadoResidentesDTO;
import cl.ufro.isoft.rickmorty.dto.PersonajePerdidoDTO;
import cl.ufro.isoft.rickmorty.dto.PersonajesDTO;
import cl.ufro.isoft.rickmorty.dto.PersonajesNDTO;
import cl.ufro.isoft.rickmorty.dto.UbicacionDTO;

@Service
public class RyMService {
        private final RyMApiClient apiClient;
        private final RestClient restClient;
        private final String urlPersonajes = "https://rickandmortyapi.com/api";

        public RyMService(RyMApiClient apiClient, Builder rcBuilder) {
                this.apiClient = apiClient;
                this.restClient = rcBuilder.baseUrl(urlPersonajes).build();
        }

        public List<EpisodeSummary> getEpisodesBySeason(int season) {
                List<RyMEpisodeApiResponse.RyMEpisode> rawEpisodes = apiClient.getEpisodesBySeason(season);

                return rawEpisodes.stream()
                                .map(ep -> new EpisodeSummary(
                                                ep.getEpisode(),
                                                ep.getName(),
                                                ep.getAirDate(),
                                                ep.getCharacters() != null ? ep.getCharacters().size() : 0))
                                .toList();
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
                                        episodeCount);
                }

                return new CharacterSpecies(species, total, frecuenteDto);
        }

        public List<PersonajePerdidoDTO> personajesPerdidoS() {
                PersonajesDTO personajes = restClient.get().uri("/character")
                                .accept(MediaType.APPLICATION_JSON).retrieve()
                                .body(PersonajesDTO.class);
                List<PersonajesNDTO> personajesDTOs = personajes.results()
                                .stream().filter(x -> x.status().equals("unknown") && x.id() < 101).toList();
                return personajesDTOs.stream()
                                .map(x -> new PersonajePerdidoDTO(x.id(), x.name(),
                                                x.gender(), x.location().name(),
                                                x.episode().stream().count()))
                                .toList();
        }

        public CensoDTO censoUbicacionS(int id) {
                UbicacionDTO location = restClient.get().uri("/location/{id}", id)
                                .accept(MediaType.APPLICATION_JSON)
                                .retrieve()
                                .onStatus(status -> status.value() == 404, (req, res) -> {
                                        throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                                                        "Ubicación no encontrada");
                                })
                                .body(UbicacionDTO.class);

                List<String> residentUrls = location.residents();
                if (residentUrls == null || residentUrls.isEmpty()) {
                        return new CensoDTO(
                                        location.id(),
                                        location.name(),
                                        location.type(),
                                        location.dimension(),
                                        0,
                                        new EstadoResidentesDTO(0L, 0L, 0L));
                }

                List<String> ids = residentUrls.stream()
                                .map(x -> x.substring(x.lastIndexOf('/') + 1))
                                .toList();

                List<PersonajesNDTO> residents = restClient.get()
                                .uri("/character/[" + String.join(",", ids) + "]")
                                .accept(MediaType.APPLICATION_JSON).retrieve()
                                .body(new ParameterizedTypeReference<List<PersonajesNDTO>>() {
                                });

                long alive = residents.stream().filter(r -> "Alive".equals(r.status())).count();
                long dead = residents.stream().filter(r -> "Dead".equals(r.status())).count();
                long unknown = residents.stream().filter(r -> "unknown".equals(r.status())).count();

                return new CensoDTO(
                                location.id(),
                                location.name(),
                                location.type(),
                                location.dimension(),
                                residentUrls.size(),
                                new EstadoResidentesDTO(alive, dead, unknown));
        }
}
