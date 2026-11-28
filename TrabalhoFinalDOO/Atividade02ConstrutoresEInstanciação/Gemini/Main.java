package TrabalhoFinalDOO.Atividade02ConstrutoresEInstanciação.Gemini;

public class Main {
    public static void main(String[] args) {
        Musica musica1 = new Musica("Tempo Perdido", "Legião Urbana", 302);
        Musica musica2 = new Musica("Aquarela", "Toquinho", 255);
        Musica musica3 = new Musica("Evidências", "Chitãozinho & Xororó", 279);

        musica1.curtir();
        musica3.curtir();

        musica1.exibirInformacoes();
        musica2.exibirInformacoes();
        musica3.exibirInformacoes();

        musica3.descurtir();
        System.out.println("Após descurtir " + musica3.getTitulo() + ":");
        musica3.exibirInformacoes();
    }
}