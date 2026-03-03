import java.util.List;

public class Anime {
    public String nombre;
    public String genero;
    public int nroEpisodios;
    public List<String> episodios;

    public Anime(String nombre, String genero, int nroEpisodios) {
        this.nombre = nombre;
        this.genero = genero;
        this.nroEpisodios = nroEpisodios;
    }

    @Override
    public String toString() {
        return "Anime: " + nombre +
               ", Genero: " + genero +
               ", Nro Episodios: " + nroEpisodios;
    }
}