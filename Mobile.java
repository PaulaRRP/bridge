public class Mobile implements Plataforma {

    @Override
    public void reproduzir(String titulo) {
        System.out.println("Mobile: Reproduzindo '" + titulo + "' no celular");
    }

    @Override
    public void pausar() {
        System.out.println("Mobile: Vídeo pausado");
    }

    @Override
    public void ajustarQualidade(String qualidade) {
        System.out.println("Mobile: Qualidade ajustada para " + qualidade);
    }

    @Override
    public String getNomePlataforma() {
        return "Mobile";
    }
}