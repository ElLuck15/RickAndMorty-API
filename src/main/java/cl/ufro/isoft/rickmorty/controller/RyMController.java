package cl.ufro.isoft.rickmorty.controller;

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
