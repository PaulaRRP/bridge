public class Serie extends ConteudoStreaming {
    private String titulo;
    private int temporada;
    private int episodio;

    public Serie(Plataforma plataforma, String titulo, int temporada, int episodio) {
        super(plataforma);
        this.titulo = titulo;
        this.temporada = temporada;
        this.episodio = episodio;
    }

    @Override
    public void assistir() {
        System.out.println("\n=== Iniciando Série ===");
        System.out.println("Título: " + titulo);
        System.out.println("Temporada " + temporada + " - Episódio " + episodio);
        System.out.println("Plataforma: " + plataforma.getNomePlataforma());
        plataforma.reproduzir(titulo + " T" + temporada + "E" + episodio);
    }

    @Override
    public String getTipo() {
        return "Série";
    }

    public String getTitulo() {
        return titulo;
    }
}