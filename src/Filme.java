public class Filme {
    private float avaliacao;

    private String titulo;
    private String genero;
    private int duracao;
    private String[] atores;

    public Filme(String titulo, String genero, int duracao, float avaliacao, String[] atores) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracao = duracao;
        this.avaliacao = avaliacao;
        this.atores = new String[4];
        if (atores != null) {
            for (int i = 0; i < Math.min(4, atores.length); i++) {
                this.atores[i] = atores[i];
            }
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public float getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(float avaliacao) {
        if (avaliacao < 0) {
            this.avaliacao = 0;
        } else if (avaliacao > 10) {
            this.avaliacao = 10;
        } else {
            this.avaliacao = avaliacao;
        }
    }

    public String[] getAtores() {
        return atores;
    }

    public void setAtores(String[] atores) {
        this.atores = atores;
    }

    @Override
    public String toString() {
        return "Título: " + titulo + " | Género: " + genero + " | Duração: " + duracao + " | Avaliação: " + avaliacao;
    }
}
