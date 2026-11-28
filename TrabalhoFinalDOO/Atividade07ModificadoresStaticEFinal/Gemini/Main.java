package TrabalhoFinalDOO.Atividade07ModificadoresStaticEFinal.Gemini;

public class Main {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario("Marcos Pereira", 3000.00);
        Gerente gerente = new Gerente("Fernanda Lima", 7500.00, "Tecnologia da Informação", 1500.00);
        Estagiario estagiario = new Estagiario("Pedro Henrique", 1400.00, "Universidade Federal", 30);

        System.out.println("=== Dados do Funcionário ===");
        funcionario.apresentarDados();
        System.out.println("--------------------------------");

        gerente.apresentarDados();
        estagiario.apresentarDados();
    }
}