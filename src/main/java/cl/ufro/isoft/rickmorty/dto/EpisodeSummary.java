package cl.ufro.isoft.rickmorty.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

public class EpisodeSummary {
    private String codigo;
    private String nombre;

    @JsonProperty("fecha_emision")
    private String fechaEmision;

    @JsonProperty("total_personajes")
    private int totalPersonajes;

    public EpisodeSummary() {
    }

    public EpisodeSummary(String codigo, String nombre, String fechaEmision, int totalPersonajes) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.fechaEmision = fechaEmision;
        this.totalPersonajes = totalPersonajes;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(String fechaEmision) { this.fechaEmision = fechaEmision; }

    public int getTotalPersonajes() { return totalPersonajes; }
    public void setTotalPersonajes(int totalPersonajes) { this.totalPersonajes = totalPersonajes; }

    
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class RyMEpisodeApiResponse {

        private Info info;
        private List<RyMEpisode> results;

        public Info getInfo() { return info; }
        public void setInfo(Info info) { this.info = info; }

        public List<RyMEpisode> getResults() { return results; }
        public void setResults(List<RyMEpisode> results) { this.results = results; }

        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Info {
            private String next;

            public String getNext() { return next; }
            public void setNext(String next) { this.next = next; }
        }

        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class RyMEpisode {
            private String name;

            @JsonProperty("air_date")
            private String airDate;

            private String episode;
            private List<String> characters;

            public String getName() { return name; }
            public void setName(String name) { this.name = name; }

            public String getAirDate() { return airDate; }
            public void setAirDate(String airDate) { this.airDate = airDate; }

            public String getEpisode() { return episode; }
            public void setEpisode(String episode) { this.episode = episode; }

            public List<String> getCharacters() { return characters; }
            public void setCharacters(List<String> characters) { this.characters = characters; }
        }
    }
}
