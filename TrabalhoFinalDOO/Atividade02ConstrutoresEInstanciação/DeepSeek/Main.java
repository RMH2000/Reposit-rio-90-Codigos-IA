package TrabalhoFinalDOO.Atividade02ConstrutoresEInstanciação.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        Musica musica1 = new Musica("Aquarela", "Toquinho", 240);
        Musica musica2 = new Musica("Garota de Ipanema", "Tom Jobim", 180);
        Musica musica3 = new Musica("Anunciação", "Alceu Valença", 220);

        System.out.println("Informações iniciais das músicas:");
        musica1.exibirInformacoes();
        musica2.exibirInformacoes();
        musica3.exibirInformacoes();

        System.out.println("Curtindo a música 1...");
        musica1.curtir();
        musica1.exibirInformacoes();

        System.out.println("Descurtindo a música 1...");
        musica1.descurtir();
        musica1.exibirInformacoes();

        System.out.println("Curtindo as músicas 2 e 3...");
        musica2.curtir();
        musica3.curtir();

        musica2.exibirInformacoes();
        musica3.exibirInformacoes();
    }
}