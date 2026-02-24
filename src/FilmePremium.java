public class FilmePremium extends Filme {
    private float precoBilhete;

    public FilmePremium(String titulo, String genero, int duracao, float avaliacao, String[] atores, float precoBilhete) {
        super(titulo, genero, duracao, avaliacao, atores);
        this.precoBilhete = precoBilhete;
    }

    public float getPrecoBilhete() {
        return precoBilhete;
    }

    public void setPrecoBilhete(float precoBilhete) {
        this.precoBilhete = precoBilhete;
    }

    @Override
    public String toString() {
        return super.toString() + " | Preço Bilhete: " + precoBilhete + "€";
    }
}
