package cl.ufro.isoft.rickmorty.service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClient.Builder;
import org.springframework.web.server.ResponseStatusException;
import cl.ufro.isoft.rickmorty.dto.CensoDTO;
import cl.ufro.isoft.rickmorty.dto.EstadoResidentesDTO;
import cl.ufro.isoft.rickmorty.dto.PersonajePerdidoDTO;
import cl.ufro.isoft.rickmorty.dto.PersonajesDTO;
import cl.ufro.isoft.rickmorty.dto.PersonajesNDTO;
import cl.ufro.isoft.rickmorty.dto.UbicacionDTO;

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
                .stream().filter(x -> x.status().equals("unknown")).toList();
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
                    throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ubicación no encontrada");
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
                .body(new ParameterizedTypeReference<List<PersonajesNDTO>>() {});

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
