public class SmartTV implements Plataforma {

    @Override
    public void reproduzir(String titulo) {
        System.out.println("SmartTV: Reproduzindo '" + titulo);
    }

    @Override
    public void pausar() {
        System.out.println("SmartTV: Vídeo pausado");
    }

    @Override
    public void ajustarQualidade(String qualidade) {
        System.out.println("SmartTV: Qualidade ajustada para " + qualidade);
    }

    @Override
    public String getNomePlataforma() {
        return "Smart TV";
    }
}