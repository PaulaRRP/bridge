public interface Plataforma {
    void reproduzir(String titulo);
    void pausar();
    void ajustarQualidade(String qualidade);
    String getNomePlataforma();
}