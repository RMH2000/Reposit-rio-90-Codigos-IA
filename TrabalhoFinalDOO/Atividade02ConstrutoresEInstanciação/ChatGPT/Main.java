package TrabalhoFinalDOO.Atividade02ConstrutoresEInstanciação.ChatGPT;

public class Main {
    public static void main(String[] args) {

        Musica musica1 = new Musica("Blinding Lights", "The Weeknd", 200);
        Musica musica2 = new Musica("Numb", "Linkin Park", 187);
        Musica musica3 = new Musica("Billie Jean", "Michael Jackson", 294);

        musica1.curtir();
        musica3.curtir();

        musica1.exibirInformacoes();
        musica2.exibirInformacoes();
        musica3.exibirInformacoes();

        System.out.println("Duração de Numb em minutos: "
                + musica2.duracaoEmMinutos());
    }
}