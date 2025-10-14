public class Main {
    public static void main(String[] args) {
        Plataforma smartTV = new SmartTV();
        Plataforma mobile = new Mobile();
        Plataforma desktop = new Desktop();

        System.out.println("\n--- Teste filme na smartTV ---");
        ConteudoStreaming filmeTV = new Filme(smartTV, "Carandiru", 175);
        filmeTV.assistir();
        filmeTV.mudarQualidade("4K");
        filmeTV.pausarConteudo();

        System.out.println("\n--- Teste série no celular ---");
        ConteudoStreaming serieMobile = new Serie(mobile, "Sense8", 5, 14);
        serieMobile.assistir();
        serieMobile.mudarQualidade("720p");


        System.out.println("\n--- Teste música no desktop ---");
        ConteudoStreaming musicaPC = new Musica(desktop, "Aurora", "Infections of a Different Kind");
        musicaPC.assistir();
        musicaPC.mudarQualidade("4K HDR");
    }
}