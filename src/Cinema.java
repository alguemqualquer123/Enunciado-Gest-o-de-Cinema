import java.util.ArrayList;
import java.util.List;

public class Cinema {
    private String nomeCinema;
    private List<Filme> filmes;

    public Cinema(String nomeCinema) {
        this.nomeCinema = nomeCinema;
        this.filmes = new ArrayList<>();
    }

    public String getNomeCinema() {
        return nomeCinema;
    }

    public void setNomeCinema(String nomeCinema) {
        this.nomeCinema = nomeCinema;
    }

    public List<Filme> getFilmes() {
        return filmes;
    }

    public void adicionarFilme(Filme f) {
        filmes.add(f);
    }

    public List<Filme> listarFilmes() {
        if (filmes.isEmpty()) {
            System.out.println("Nenhum filme disponível.");
            return null;
        }
        return filmes;
    }
}