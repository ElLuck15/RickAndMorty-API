package cl.ufro.isoft.rickmorty.dto;

public class CharacterSpecies {
    private String especie;
    private String total_personajes;
    private int personaje_frecuente;
    private String nombre;
    private int episodios;

    public int getEpisodios() {
        return episodios;
    }
    public String getEspecie() {
        return especie;
    }
    public String getNombre() {
        return nombre;
    }
    public int getPersonaje_frecuente() {
        return personaje_frecuente;
    }
    public String getTotal_personajes() {
        return total_personajes;
    }

    public void setEpisodios(int episodios) {
        this.episodios = episodios;
    }
    public void setEspecie(String especie) {
        this.especie = especie;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setPersonaje_frecuente(int personaje_frecuente) {
        this.personaje_frecuente = personaje_frecuente;
    }
    public void setTotal_personajes(String total_personajes) {
        this.total_personajes = total_personajes;
    }
}
