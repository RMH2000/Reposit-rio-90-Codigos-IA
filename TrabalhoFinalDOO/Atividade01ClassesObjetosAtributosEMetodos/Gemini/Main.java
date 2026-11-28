package TrabalhoFinalDOO.Atividade01ClassesObjetosAtributosEMetodos.Gemini;

public class Main {
    public static void main(String[] args) {
        Musica musica1 = new Musica("Tempo Perdido", "Legião Urbana", 302);
        Musica musica2 = new Musica("Evidências", "Chitãozinho & Xororó", 279);
        Musica musica3 = new Musica("Bohemian Rhapsody", "Queen", 354);

        System.out.println("=== ESTADO INICIAL DAS MÚSICAS ===");
        musica1.exibirInformacoes();
        musica2.exibirInformacoes();
        musica3.exibirInformacoes();

        musica1.curtir();
        musica3.curtir();

        System.out.println("=== APÓS CURTIR MÚSICAS 1 E 3 ===");
        musica1.exibirInformacoes();
        musica2.exibirInformacoes();
        musica3.exibirInformacoes();

        musica1.descurtir();

        System.out.println("=== APÓS DESCURTIR MÚSICA 1 ===");
        musica1.exibirInformacoes();
    }
}
