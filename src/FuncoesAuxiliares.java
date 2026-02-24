import java.util.ArrayList;
import java.util.List;

public
class FuncoesAuxiliares {

    public static List<Filme> listarFilmesPorGenero(List<Filme> filmes, String genero) {
        List<Filme> resultado = new ArrayList<>();

        if (filmes == null || filmes.isEmpty()) {
            System.out.println("Nenhum filme disponível.");
            return null;
        }

        for (Filme f : filmes) {
            if (f.getGenero().equalsIgnoreCase(genero)) {
                resultado.add(f);
            }
        }

        if (resultado.isEmpty()) {
            System.out.println("Nenhum filme encontrado para o género " + genero);
            return null;
        }

        return resultado;
    }

    public static Filme encontrarFilmeMaisLongo(List<Filme> filmes) {
        if (filmes == null || filmes.isEmpty()) {
            System.out.println("Nenhum filme disponível.");
            return null;
        }

        int maxDuracao = -1;
        Filme filmeMaisLongo = null;

        for (Filme f : filmes) {
            if (f.getDuracao() >= maxDuracao) {
                maxDuracao = f.getDuracao();
                filmeMaisLongo = f;
            }
        }

        return filmeMaisLongo;
    }

    public static List<Filme> filmesComAtor(List<Filme> filmes, String ator) {
        List<Filme> resultado = new ArrayList<>();

        if (filmes == null || filmes.isEmpty()) {
            System.out.println("Nenhum filme disponível.");
            return null;
        }

        for (Filme f : filmes) {
            if (f.getAtores() != null) {
                for (String a : f.getAtores()) {
                    if (a != null && a.equalsIgnoreCase(ator)) {
                        resultado.add(f);
                        break;
                    }
                }
            }
        }

        if (resultado.isEmpty()) {
            System.out.println("Nenhum filme encontrado para o ator " + ator);
            return null;
        }

        return resultado;
    }
}