package cl.ufro.isoft.rickmorty.service;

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
