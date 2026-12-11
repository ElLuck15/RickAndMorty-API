package cl.ufro.isoft.rickmorty.dto;

import java.util.List;

public record UbicacionDTO(
        int id,
        String name,
        String type,
        String dimension,
        List<String> residents) {
}
