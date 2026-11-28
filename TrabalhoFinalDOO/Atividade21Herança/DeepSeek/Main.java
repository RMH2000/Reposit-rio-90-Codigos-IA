package TrabalhoFinalDOO.Atividade21Herança.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        Leao leao = new Leao("Simba", 6, "Dourada");
        Elefante elefante = new Elefante("Dumbo", 12, 4500.0);
        Macaco macaco = new Macaco("Chico", 4, "Bananas");

        System.out.println("=== Apresentação dos animais ===");
        leao.apresentarInformacoes();
        elefante.apresentarInformacoes();
        macaco.apresentarInformacoes();

        System.out.println("=== Sons característicos ===");
        leao.emitirSom();
        elefante.emitirSom();
        macaco.emitirSom();
        System.out.println();

        System.out.println("=== Comportamentos específicos ===");
        leao.descansar();
        elefante.tomarBanhoDeLama();
        macaco.pularEntreGalhos();
        System.out.println();

        System.out.println("=== Consultando características específicas ===");
        System.out.println("Cor da juba do leão: " + leao.getCorDaJuba());
        System.out.println("Peso do elefante: " + elefante.getPesoEmQuilos() + " kg");
        System.out.println("Alimentação favorita do macaco: " + macaco.getTipoDeAlimentacaoFavorita());
        System.out.println();

        System.out.println("=== Demonstrando uso de herança ===");
        Animal[] animais = new Animal[3];
        animais[0] = leao;
        animais[1] = elefante;
        animais[2] = macaco;

        for (int i = 0; i < animais.length; i++) {
            System.out.println("Animal " + (i + 1) + ": " + animais[i].getNome()
                    + " (" + animais[i].getEspecie() + ")");
            animais[i].emitirSom();
        }
    }
}