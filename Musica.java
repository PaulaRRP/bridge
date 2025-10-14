public class Musica extends ConteudoStreaming {
    private String artista;
    private String musica;

    public Musica(Plataforma plataforma, String artista, String musica) {
        super(plataforma);
        this.artista = artista;
        this.musica = musica;
    }

    @Override
    public void assistir() {
        System.out.println("\n=== Iniciando Música ===");
        System.out.println("Artista: " + artista);
        System.out.println("Musica: " + musica);
        System.out.println("Plataforma: " + plataforma.getNomePlataforma());
        plataforma.reproduzir(artista + " - " + musica);
    }

    @Override
    public String getTipo() {
        return "Música";
    }

    public String getArtista() {
        return artista;
    }
}