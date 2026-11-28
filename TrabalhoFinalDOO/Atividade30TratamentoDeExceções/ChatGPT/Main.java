package TrabalhoFinalDOO.Atividade30TratamentoDeExceções.ChatGPT;

public class Main {
    public static void main(String[] args) {
        Locadora locadora = new Locadora();

        Veiculo veiculo1 = new Veiculo("Fiat Uno", "ABC-1234", 100.0);
        Veiculo veiculo2 = new Veiculo("Honda Civic", "DEF-5678", 200.0);

        locadora.cadastrarVeiculo(veiculo1);
        locadora.cadastrarVeiculo(veiculo2);

        Locacao locacao = null;

        // Locação válida
        try {
            System.out.println("=== LOCAÇÃO VÁLIDA ===");

            locacao = locadora.realizarLocacao("ABC-1234", 5);
            locacao.apresentarLocacao();

        } catch (LocacaoInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());

        } finally {
            System.out.println("Operação de locação finalizada.\n");
        }

        // Tentativa de locar veículo indisponível
        try {
            System.out.println("=== VEÍCULO INDISPONÍVEL ===");

            locadora.realizarLocacao("ABC-1234", 3);

        } catch (LocacaoInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());

        } finally {
            System.out.println("Operação finalizada.\n");
        }

        // Tentativa com quantidade inválida de diárias
        try {
            System.out.println("=== QUANTIDADE INVÁLIDA ===");

            locadora.realizarLocacao("DEF-5678", 0);

        } catch (LocacaoInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());

        } finally {
            System.out.println("Operação finalizada.\n");
        }

        // Tentativa com veículo inexistente
        try {
            System.out.println("=== VEÍCULO INEXISTENTE ===");

            locadora.realizarLocacao("XYZ-9999", 2);

        } catch (LocacaoInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());

        } finally {
            System.out.println("Operação finalizada.\n");
        }

        // Devolução do veículo
        try {
            System.out.println("=== DEVOLUÇÃO ===");

            if (locacao != null) {
                locacao.liberarVeiculo();
            }

            System.out.println("Disponibilidade do veículo: "
                    + (veiculo1.isDisponivel() ? "Disponível" : "Indisponível"));

        } finally {
            System.out.println("Processo de devolução finalizado.");
        }
    }
}