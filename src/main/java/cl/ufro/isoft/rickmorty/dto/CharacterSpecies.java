package cl.ufro.isoft.rickmorty.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CharacterSpecies {
    private String especie;

    @JsonProperty("total_personajes")
    private int totalPersonajes;

    @JsonProperty("personaje_frecuente")
    private PersonajeFrecuente personajeMasFrecuente;

    public CharacterSpecies(String especie, int totalPersonajes, PersonajeFrecuente personajeMasFrecuente) {
        this.especie = especie;
        this.totalPersonajes = totalPersonajes;
        this.personajeMasFrecuente = personajeMasFrecuente;
    }
    
    public String getEspecie() {
        return especie;
    }
    public void setEspecie(String especie) {
        this.especie = especie;
    }
    public int getTotalPersonajes() {
        return totalPersonajes;
    }
    public void setTotalPersonajes(int totalPersonajes) {
        this.totalPersonajes = totalPersonajes;
    }
    public PersonajeFrecuente getPersonajeMasFrecuente() {
        return personajeMasFrecuente;
    }
    public void setPersonajeMasFrecuente(PersonajeFrecuente personajeMasFrecuente) {
        this.personajeMasFrecuente = personajeMasFrecuente;
    }

    public static class PersonajeFrecuente {
        private int id;
        private String nombre;
        private int episodios;

        public PersonajeFrecuente(int id, String nombre, int episodios) {
            this.id = id;
            this.nombre = nombre;
            this.episodios = episodios;
        }

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }

        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }

        public int getEpisodios() { return episodios; }
        public void setEpisodios(int episodios) { this.episodios = episodios; }
    }
    
   
    //deserializacion
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class RyMApiResponse {
        private Info info;
        private List<RyMCharacter> results;

        public Info getInfo() { return info; }
        public void setInfo(Info info) { this.info = info; }

        public List<RyMCharacter> getResults() { return results; }
        public void setResults(List<RyMCharacter> results) { this.results = results; }

        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class Info {
            private int count;
            private String next;

            public int getCount() { return count; }
            public void setCount(int count) { this.count = count; }

            public String getNext() { return next; }
            public void setNext(String next) { this.next = next; }
        }

        @JsonIgnoreProperties(ignoreUnknown = true)
        public static class RyMCharacter {
            private int id;
            private String name;
            private List<String> episode;

            public int getId() { return id; }
            public void setId(int id) { this.id = id; }

            public String getName() { return name; }
            public void setName(String name) { this.name = name; }

            public List<String> getEpisode() { return episode; }
            public void setEpisode(List<String> episode) { this.episode = episode; }
        }
    }
}
