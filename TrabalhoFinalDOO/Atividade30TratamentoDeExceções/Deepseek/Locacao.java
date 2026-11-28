package TrabalhoFinalDOO.Atividade30TratamentoDeExceções.Deepseek;

// Arquivo: Locacao.java

public class Locacao {
    private Veiculo veiculo;
    private int quantidadeDeDiarias;

    public Locacao(Veiculo veiculo, int quantidadeDeDiarias) throws LocacaoInvalidaException {
        if (veiculo == null) {
            throw new LocacaoInvalidaException(
                    "Veículo inexistente. Não é possível realizar a locação.");
        }

        if (!veiculo.estaDisponivel()) {
            throw new LocacaoInvalidaException(
                    "Veículo de placa " + veiculo.getPlaca() + " está indisponível para locação.");
        }

        if (quantidadeDeDiarias <= 0) {
            throw new LocacaoInvalidaException(
                    "Quantidade de diárias inválida. Deve ser maior que zero.");
        }

        this.veiculo = veiculo;
        this.quantidadeDeDiarias = quantidadeDeDiarias;
        this.veiculo.ocupar();
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public int getQuantidadeDeDiarias() {
        return quantidadeDeDiarias;
    }

    public double calcularValorTotal() {
        return veiculo.getPrecoDaDiaria() * quantidadeDeDiarias;
    }

    public void liberarVeiculo() {
        if (veiculo != null) {
            veiculo.liberar();
            System.out.println("Veículo de placa " + veiculo.getPlaca()
                    + " liberado após a devolução.");
        }
    }

    public void exibirInformacoes() {
        System.out.println("Locação registrada:");
        System.out.println("Modelo: " + veiculo.getModelo());
        System.out.println("Placa: " + veiculo.getPlaca());
        System.out.println("Quantidade de diárias: " + quantidadeDeDiarias);
        System.out.println("Valor total: R$ " + String.format("%.2f", calcularValorTotal()));
        System.out.println();
    }
}