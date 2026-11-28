package TrabalhoFinalDOO.Atividade30TratamentoDeExceções.ChatGPT;

public class Locacao {
    private Veiculo veiculo;
    private int quantidadeDiarias;

    public Locacao(Veiculo veiculo, int quantidadeDiarias)
            throws LocacaoInvalidaException {

        if (veiculo == null) {
            throw new LocacaoInvalidaException("Veículo inexistente.");
        }

        if (!veiculo.isDisponivel()) {
            throw new LocacaoInvalidaException("Veículo indisponível.");
        }

        if (quantidadeDiarias <= 0) {
            throw new LocacaoInvalidaException(
                "A quantidade de diárias deve ser maior que zero."
            );
        }

        this.veiculo = veiculo;
        this.quantidadeDiarias = quantidadeDiarias;
        veiculo.ocupar();
    }

    public double calcularValorTotal() {
        return veiculo.getPrecoDiaria() * quantidadeDiarias;
    }

    public void liberarVeiculo() {
        if (veiculo != null) {
            veiculo.liberar();
            System.out.println("Veículo devolvido com sucesso.");
        }
    }

    public void apresentarLocacao() {
        System.out.println("Veículo: " + veiculo.getModelo());
        System.out.println("Placa: " + veiculo.getPlaca());
        System.out.println("Quantidade de diárias: " + quantidadeDiarias);
        System.out.println("Valor total: R$ " + calcularValorTotal());
    }
}