package cl.ufro.isoft.rickmorty.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;

import cl.ufro.isoft.rickmorty.dto.EpisodeSummary;
import cl.ufro.isoft.rickmorty.dto.CharacterSpecies;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpClientErrorException.NotFound;

import cl.ufro.isoft.rickmorty.dto.CensoDTO;
import cl.ufro.isoft.rickmorty.dto.PersonajePerdidoDTO;
import cl.ufro.isoft.rickmorty.service.RyMService;

@RestController
public class RyMController {
    private final RyMService ryMService;

    public RyMController(RyMService ryMService){
        super();
        this.ryMService = ryMService;
    }

    @GetMapping("/episodes/season/{season}")
    public ResponseEntity<?> getEpisodesBySeason(@PathVariable int season) {
        if (season <= 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("La temporada " + season + " no existe.");
        }
        try {
            List<EpisodeSummary> episodes = ryMService.getEpisodesBySeason(season);
            return ResponseEntity.ok(episodes);
        } catch (HttpClientErrorException.NotFound e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se encontraron episodios para la temporada: " + season);
        }
    }
}
    @GetMapping("/characters/species-dominance/{species}")
    public ResponseEntity<?> getSpeciesSummary(@PathVariable String species) {
        try {
            CharacterSpecies result = ryMService.getSpeciesStats(species);
            return ResponseEntity.ok(result);
        } catch (HttpClientErrorException.NotFound e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se encontraron personajes para la especie: " + species);
        }
    private final RyMService miService;

    public RyMController(RyMService miService) {
        this.miService = miService;
    }

    @GetMapping("characters/lost")
    public ResponseEntity<List<PersonajePerdidoDTO>> personajesPerdidoC() {
        return ResponseEntity.ok(miService.personajesPerdidoS());
    }

    @GetMapping("/locations/{id}/census")
    public ResponseEntity<CensoDTO> censoUbicacionC(@PathVariable int id) {
        try {
            return ResponseEntity.ok(miService.censoUbicacionS(id));
        } catch (NotFound e) {
            return ResponseEntity.notFound().build();
        }
    }
}
