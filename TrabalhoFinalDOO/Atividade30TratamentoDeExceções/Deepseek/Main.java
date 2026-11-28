package TrabalhoFinalDOO.Atividade30TratamentoDeExceções.Deepseek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        Veiculo veiculo1 = new Veiculo("Fiat Uno", "ABC-1234", 80.00);
        Veiculo veiculo2 = new Veiculo("Honda Civic", "XYZ-5678", 150.00);
        Veiculo veiculo3 = new Veiculo("Toyota Corolla", "DEF-9012", 180.00);

        System.out.println("=== Veículos cadastrados ===");
        veiculo1.exibirInformacoes();
        veiculo2.exibirInformacoes();
        veiculo3.exibirInformacoes();

        Locacao locacaoValida = null;

        System.out.println("=== Locação válida ===");
        try {
            locacaoValida = new Locacao(veiculo1, 3);
            System.out.println("Locação realizada com sucesso!");
            locacaoValida.exibirInformacoes();
        } catch (LocacaoInvalidaException e) {
            System.out.println("Erro de locação: " + e.getMessage());
        } finally {
            System.out.println("Fim do processo de locação.");
        }
        System.out.println();

        System.out.println("=== Tentativa com diárias iguais a zero ===");
        try {
            new Locacao(veiculo2, 0);
            System.out.println("Locação realizada com sucesso!");
        } catch (LocacaoInvalidaException e) {
            System.out.println("Erro de locação: " + e.getMessage());
        } finally {
            System.out.println("Fim do processo de locação.");
        }
        System.out.println();

        System.out.println("=== Tentativa com diárias negativas ===");
        try {
            new Locacao(veiculo2, -5);
            System.out.println("Locação realizada com sucesso!");
        } catch (LocacaoInvalidaException e) {
            System.out.println("Erro de locação: " + e.getMessage());
        } finally {
            System.out.println("Fim do processo de locação.");
        }
        System.out.println();

        System.out.println("=== Tentativa com veículo inexistente ===");
        try {
            new Locacao(null, 2);
            System.out.println("Locação realizada com sucesso!");
        } catch (LocacaoInvalidaException e) {
            System.out.println("Erro de locação: " + e.getMessage());
        } finally {
            System.out.println("Fim do processo de locação.");
        }
        System.out.println();

        System.out.println("=== Tentativa com veículo já locado ===");
        try {
            new Locacao(veiculo1, 2);
            System.out.println("Locação realizada com sucesso!");
        } catch (LocacaoInvalidaException e) {
            System.out.println("Erro de locação: " + e.getMessage());
        } finally {
            System.out.println("Fim do processo de locação.");
        }
        System.out.println();

        System.out.println("=== Devolvendo o veículo da locação válida ===");
        if (locacaoValida != null) {
            locacaoValida.liberarVeiculo();
            System.out.println("Veículo disponível novamente? " + veiculo1.estaDisponivel());
        }
        System.out.println();

        System.out.println("=== Nova locação do veículo liberado ===");
        Locacao novaLocacao = null;
        try {
            novaLocacao = new Locacao(veiculo1, 5);
            System.out.println("Locação realizada com sucesso!");
            novaLocacao.exibirInformacoes();
        } catch (LocacaoInvalidaException e) {
            System.out.println("Erro de locação: " + e.getMessage());
        } finally {
            System.out.println("Fim do processo de locação.");
        }
        System.out.println();

        System.out.println("=== Devolvendo a nova locação ===");
        if (novaLocacao != null) {
            novaLocacao.liberarVeiculo();
        }
    }
}