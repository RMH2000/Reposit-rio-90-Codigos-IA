package TrabalhoFinalDOO.Atividade07ModificadoresStaticEFinal.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos Andrade", 5000.00, 1500.00);
        Estagiario estagiario = new Estagiario("Ana Silva", 1200.00, 20, "Sistemas de Informação");

        gerente.apresentarDados();
        estagiario.apresentarDados();
    }
}
