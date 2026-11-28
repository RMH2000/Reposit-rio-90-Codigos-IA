package TrabalhoFinalDOO.Atividade21Herança.Gemini;

public class Main {
    public static void main(String[] args) {
        Leao leao = new Leao("Simba", 6, "Dourada e escura");
        Elefante elefante = new Elefante("Dumbo", 14, 1.85);
        Macaco macaco = new Macaco("Chico", 4, "Banana");

        leao.apresentarInformacoes();
        leao.emitirSom();
        leao.cacarEmGrupo();
        System.out.println("--------------------------------");

        elefante.apresentarInformacoes();
        elefante.emitirSom();
        elefante.borrifarAgua();
        System.out.println("--------------------------------");

        macaco.apresentarInformacoes();
        macaco.emitirSom();
        macaco.pularEntreGalhos();
        System.out.println("--------------------------------");
    }
}