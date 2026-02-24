import java.util.List;
import java.util.stream.Collectors;



public class Main {


    public static void main(String[] args) {
        Logger logger = new Logger();
        Cinema cinema = new Cinema("Cinema Center");

        String[] atores1 = {"Keanu Reeves", "Laurence Fishburne", "Carrie-Anne Moss", "Hugo Weaving"};
        Filme filme1 = new Filme("Matrix", "Ação", 120, 8.5f, atores1);

        String[] atores2 = {"Robert Downey Jr.", "Chris Evans", "Scarlett Johansson", "Chris Hemsworth"};
        Filme filme2 = new Filme("Vingadores", "Ação", 143, 8.0f, atores2);

        String[] atores3 = {"Leonardo DiCaprio", "Kate Winslet", "Billy Zane", "Kathy Bates"};
        Filme filme3 = new Filme("Titanic", "Romance", 194, 7.8f, atores3);

        String[] atores4 = {"Daniel Radcliffe", "Emma Watson", "Rupert Grint", "Richard Harris"};
        Filme filme4 = new Filme("Harry Potter", "Fantasia", 152, 9.0f, atores4);

        String[] atores5 = {"Sam Neill", "Laura Dern", "Jeff Goldblum", "Richard Attenborough"};
        Filme filme5 = new Filme("Jurassic Park", "Aventura", 127, 8.0f, atores5);

        String[] atores6 = {"Christian Bale", "Heath Ledger", "Aaron Eckhart", "Michael Caine"};
        FilmePremium filmePremium = new FilmePremium("The Dark Knight", "Ação", 152, 9.2f, atores6, 12.50f);

        cinema.adicionarFilme(filme1);
        cinema.adicionarFilme(filme2);
        cinema.adicionarFilme(filme3);
        cinema.adicionarFilme(filme4);
        cinema.adicionarFilme(filme5);
        cinema.adicionarFilme(filmePremium);

        logger.info("=== LISTA DE FILMES ===");
        List<Filme> listaFilmes = cinema.listarFilmes();
        if (listaFilmes != null) {
            for (Filme f : listaFilmes) {
                logger.info(f.toString());
            }
        }

        logger.info(" CONSULTAS COM STREAMS");

        logger.info(" Filmes com avaliação acima de 7");
        List<Filme> filmesAcimaDe7 = cinema.getFilmes().stream()
                .filter(f -> f.getAvaliacao() > 7)
                .collect(Collectors.toList());
        for (Filme f : filmesAcimaDe7) {
            logger.info(f.toString());
        }

        logger.info(" Títulos dos filmes");
        List<String> titulos = cinema.getFilmes().stream()
                .map(Filme::getTitulo)
                .collect(Collectors.toList());
        for (String titulo : titulos) {
            logger.info(titulo);
        }

        logger.info(" Soma das avaliações");
        float somaAvaliacoes = cinema.getFilmes().stream()
                .map(f -> f.getAvaliacao())
                .reduce(0f, Float::sum);
        logger.info("Soma das avaliações: " + somaAvaliacoes);

        logger.info(" Média das avaliações");
        double mediaAvaliacoes = cinema.getFilmes().stream()
                .mapToDouble(f -> f.getAvaliacao())
                .average()
                .orElse(0.0);
        logger.info("Média das avaliações: " + String.format("%.2f", mediaAvaliacoes));

        logger.info(" FUNÇÕES AUXILIARES");

        logger.info(" Filmes do género Ação");
        List<Filme> filmesAcao = FuncoesAuxiliares.listarFilmesPorGenero(cinema.getFilmes(), "Ação");
        if (filmesAcao != null) {
            for (Filme f : filmesAcao) {
                logger.info(f.toString());
            }
        }

        logger.info(" Filme mais longo");
        Filme filmeMaisLongo = FuncoesAuxiliares.encontrarFilmeMaisLongo(cinema.getFilmes());
        if (filmeMaisLongo != null) {
            logger.info(filmeMaisLongo.toString());
        }

        logger.info(" Filmes com Leonardo DiCaprio");
        List<Filme> filmesLeonardo = FuncoesAuxiliares.filmesComAtor(cinema.getFilmes(), "Leonardo DiCaprio");
        if (filmesLeonardo != null) {
            for (Filme f : filmesLeonardo) {
                logger.info(f.toString());
            }
        }

    }
}