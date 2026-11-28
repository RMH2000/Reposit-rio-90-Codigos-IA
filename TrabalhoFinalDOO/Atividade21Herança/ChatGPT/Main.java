package TrabalhoFinalDOO.Atividade21Herança.ChatGPT;

public class Main {
    public static void main(String[] args) {
        Leao leao = new Leao("Simba", 8, 25.5);
        Elefante elefante = new Elefante("Dumbo", 12, 180.0);
        Macaco macaco = new Macaco("George", 5, "Marrom");

        System.out.println("=== LEÃO ===");
        leao.apresentarInformacoes();
        leao.emitirSom();
        leao.cacar();

        System.out.println("\n=== ELEFANTE ===");
        elefante.apresentarInformacoes();
        elefante.emitirSom();
        elefante.jogarAgua();

        System.out.println("\n=== MACACO ===");
        macaco.apresentarInformacoes();
        macaco.emitirSom();
        macaco.subirArvore();
    }
}