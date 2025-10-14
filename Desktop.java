public class Desktop implements Plataforma {

    @Override
    public void reproduzir(String titulo) {
        System.out.println("Desktop: Reproduzindo '" + titulo + "' no computador");
    }

    @Override
    public void pausar() {
        System.out.println("Desktop: Midia pausado");
    }

    @Override
    public void ajustarQualidade(String qualidade) {
        System.out.println("Desktop: Qualidade ajustada para " + qualidade);
    }

    @Override
    public String getNomePlataforma() {
        return "Desktop";
    }
}