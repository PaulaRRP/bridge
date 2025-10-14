public class MusicaAoVivo extends ConteudoStreaming {
    private String artista;
    private String evento;

    public MusicaAoVivo(Plataforma plataforma, String artista, String evento) {
        super(plataforma);
        this.artista = artista;
        this.evento = evento;
    }

    @Override
    public void assistir() {
        System.out.println("\n=== Iniciando Show Ao Vivo ===");
        System.out.println("Artista: " + artista);
        System.out.println("Evento: " + evento);
        System.out.println("Plataforma: " + plataforma.getNomePlataforma());
        plataforma.reproduzir(artista + " - " + evento + " (AO VIVO)");
    }

    @Override
    public String getTipo() {
        return "Música Ao Vivo";
    }

    public String getArtista() {
        return artista;
    }
}