package cl.ufro.isoft.rickmorty.dto;

public record CensoDTO(int id, String nombre, String tipo,
                String dimension, int total_residentes, EstadoResidentesDTO estado_residentes) {

}
