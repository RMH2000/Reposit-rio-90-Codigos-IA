package TrabalhoFinalDOO.Atividade07ModificadoresStaticEFinal.ChatGPT;

public class Main {
    public static void main(String[] args) {

        Gerente gerente = new Gerente(
                "Carlos Silva", 5000.00, "Tecnologia", 1500.00
        );

        Estagiario estagiario = new Estagiario(
                "Ana Souza", 1200.00, 6, "Sistemas de Informação"
        );

        gerente.apresentarDados();

        System.out.println();

        estagiario.apresentarDados();
    }
}