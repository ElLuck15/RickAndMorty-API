package cl.ufro.isoft.rickmorty.dto;

import java.util.List;

public record PersonajesNDTO(int id, String name, String gender,
        LocationDTO location, List<String> episode, String status) {
}
