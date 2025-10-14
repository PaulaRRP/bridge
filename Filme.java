public class Filme extends ConteudoStreaming {
    private String titulo;
    private int duracaoEmMinutos;

    public Filme(Plataforma plataforma, String titulo, int duracaoEmMinutos) {
        super(plataforma);
        this.titulo = titulo;
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    @Override
    public void assistir() {
        System.out.println("\nIniciando Filme");
        System.out.println("Título: " + titulo);
        System.out.println("Duração: " + duracaoEmMinutos + " minutos");
        System.out.println("Plataforma: " + plataforma.getNomePlataforma());
        plataforma.reproduzir(titulo);
    }

    @Override
    public String getTipo() {
        return "Filme";
    }

    public String getTitulo() {
        return titulo;
    }
}