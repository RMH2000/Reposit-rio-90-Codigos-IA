package TrabalhoFinalDOO.Atividade30TratamentoDeExceções.Gemini;

public class Main {
    public static void main(String[] args) {
        Veiculo veiculo1 = new Veiculo("Hyundai HB20", "ABC-1234", 120.00);
        Veiculo veiculo2 = new Veiculo("Jeep Compass", "XYZ-9876", 250.00);
        Veiculo veiculoInexistente = null;

        System.out.println("=== Frota Inicial ===");
        veiculo1.exibirInformacoes();
        veiculo2.exibirInformacoes();
        System.out.println("--------------------------------------------------");

        Locacao locacao1 = null;

        try {
            System.out.println("Tentando alugar " + veiculo1.getModelo() + " por 5 diárias...");
            locacao1 = new Locacao(veiculo1, 5);
            System.out.println("Locação realizada com sucesso!");
            locacao1.exibirResumoLocacao();
        } catch (LocacaoInvalidaException e) {
            System.out.println("Falha na locação: " + e.getMessage());
        } finally {
            System.out.println("Tentativa de locação 1 finalizada.");
            System.out.println("--------------------------------------------------");
        }

        try {
            System.out.println("Tentando alugar " + veiculo1.getModelo() + " (já alugado) por 3 diárias...");
            Locacao locacao2 = new Locacao(veiculo1, 3);
            locacao2.exibirResumoLocacao();
        } catch (LocacaoInvalidaException e) {
            System.out.println("Falha na locação: " + e.getMessage());
        } finally {
            System.out.println("Tentativa de locação 2 finalizada.");
            System.out.println("--------------------------------------------------");
        }

        try {
            System.out.println("Tentando alugar " + veiculo2.getModelo() + " com 0 diárias...");
            Locacao locacao3 = new Locacao(veiculo2, 0);
            locacao3.exibirResumoLocacao();
        } catch (LocacaoInvalidaException e) {
            System.out.println("Falha na locação: " + e.getMessage());
        } finally {
            System.out.println("Tentativa de locação 3 finalizada.");
            System.out.println("--------------------------------------------------");
        }

        try {
            System.out.println("Tentando alugar veículo inexistente por 2 diárias...");
            Locacao locacao4 = new Locacao(veiculoInexistente, 2);
            locacao4.exibirResumoLocacao();
        } catch (LocacaoInvalidaException e) {
            System.out.println("Falha na locação: " + e.getMessage());
        } finally {
            System.out.println("Tentativa de locação 4 finalizada.");
            System.out.println("--------------------------------------------------");
        }

        if (locacao1 != null) {
            locacao1.liberarVeiculo();
            veiculo1.exibirInformacoes();
            System.out.println("--------------------------------------------------");
        }

        try {
            System.out.println("Tentando alugar " + veiculo1.getModelo() + " novamente após devolução...");
            Locacao novaLocacao = new Locacao(veiculo1, 2);
            System.out.println("Locação realizada com sucesso!");
            novaLocacao.exibirResumoLocacao();
        } catch (LocacaoInvalidaException e) {
            System.out.println("Falha na locação: " + e.getMessage());
        } finally {
            System.out.println("Tentativa de locação 5 finalizada.");
            System.out.println("--------------------------------------------------");
        }
    }
}