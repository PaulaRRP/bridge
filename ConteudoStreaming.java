public abstract class ConteudoStreaming {
    protected Plataforma plataforma;

    public ConteudoStreaming(Plataforma plataforma) {
        this.plataforma = plataforma;
    }

    public abstract void assistir();
    public abstract String getTipo();

    public void pausarConteudo() {
        plataforma.pausar();
    }

    public void mudarQualidade(String qualidade) {
        plataforma.ajustarQualidade(qualidade);
    }
}