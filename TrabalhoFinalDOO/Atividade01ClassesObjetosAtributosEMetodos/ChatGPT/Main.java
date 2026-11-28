

public class Main {
    public static void main(String[] args) {

        Musica musica1 = new Musica("Blinding Lights", "The Weeknd", 200);
        Musica musica2 = new Musica("Numb", "Linkin Park", 187);
        Musica musica3 = new Musica("Billie Jean", "Michael Jackson", 294);

        System.out.println("=== MÚSICAS CADASTRADAS ===");

        musica1.exibirInformacoes();
        musica2.exibirInformacoes();
        musica3.exibirInformacoes();

        System.out.println("=== CURTINDO MÚSICAS ===");

        musica1.curtir();
        musica3.curtir();

        System.out.println("\n=== ATUALIZANDO INFORMAÇÕES ===");

        musica1.exibirInformacoes();
        musica2.exibirInformacoes();
        musica3.exibirInformacoes();

        System.out.println("=== DESCURTINDO MÚSICA ===");

        musica1.descurtir();

        musica1.exibirInformacoes();
    }
}