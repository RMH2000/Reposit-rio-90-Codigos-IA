package TrabalhoFinalDOO.Atividade01ClassesObjetosAtributosEMetodos.DeepSeek;

public class Main {
    public static void main(String[] args) {
        Musica musica1 = new Musica("Aquarela", "Toquinho", 210);
        Musica musica2 = new Musica("Garota de Ipanema", "Tom Jobim", 180);
        Musica musica3 = new Musica("Construção", "Chico Buarque", 240);

        System.out.println("=== Informações iniciais das músicas ===");
        musica1.exibirInformacoes();
        musica2.exibirInformacoes();
        musica3.exibirInformacoes();

        System.out.println("=== Curtindo e descurtindo músicas ===");
        musica1.curtir();
        musica2.curtir();
        musica3.curtir();
        musica2.descurtir();

        System.out.println();
        System.out.println("=== Informações atualizadas das músicas ===");
        musica1.exibirInformacoes();
        musica2.exibirInformacoes();
        musica3.exibirInformacoes();
    }
}
