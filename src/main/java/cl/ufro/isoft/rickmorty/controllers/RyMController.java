package cl.ufro.isoft.rickmorty.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import cl.ufro.isoft.rickmorty.client.RyMApiClient;
import cl.ufro.isoft.rickmorty.dto.CharacterSpecies;

@RestController
public class RyMController {
    private final RyMApiClient ryMApiClient;

    public RyMController(RyMApiClient ryMApiClient){
        super();
        this.ryMApiClient = ryMApiClient;
    }

    @GetMapping("/characters/species-dominance/{identificador}")
    public CharacterSpecies obtenerEspecies(@PathVariable String identificador){
        return ryMApiClient.obtenerEspecies(identificador);
    }
}
