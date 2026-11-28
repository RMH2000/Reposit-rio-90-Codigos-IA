package TrabalhoFinalDOO.Atividade30TratamentoDeExceções.Gemini;

public class Locacao {
    private Veiculo veiculo;
    private int quantidadeDiarias;
    private boolean ativa;

    public Locacao(Veiculo veiculo, int quantidadeDiarias) throws LocacaoInvalidaException {
        realizarLocacao(veiculo, quantidadeDiarias);
    }

    public void realizarLocacao(Veiculo veiculo, int quantidadeDiarias) throws LocacaoInvalidaException {
        if (veiculo == null) {
            throw new LocacaoInvalidaException("Veículo inexistente. Não é possível realizar a locação.");
        }
        if (!veiculo.isDisponivel()) {
            throw new LocacaoInvalidaException("O veículo " + veiculo.getModelo() + " (" + veiculo.getPlaca() + ") está indisponível no momento.");
        }
        if (quantidadeDiarias <= 0) {
            throw new LocacaoInvalidaException("A quantidade de diárias deve ser maior que zero.");
        }

        this.veiculo = veiculo;
        this.quantidadeDiarias = quantidadeDiarias;
        this.veiculo.setDisponivel(false);
        this.ativa = true;
    }

    public double calcularValorTotal() {
        if (this.veiculo == null) {
            return 0.0;
        }
        return this.veiculo.getPrecoDiaria() * this.quantidadeDiarias;
    }

    public void liberarVeiculo() {
        if (this.veiculo != null && this.ativa) {
            this.veiculo.setDisponivel(true);
            this.ativa = false;
            System.out.println("Devolução concluída: Veículo " + this.veiculo.getModelo() + " (" + this.veiculo.getPlaca() + ") liberado.");
        }
    }

    public void exibirResumoLocacao() {
        if (this.veiculo != null) {
            System.out.println("=== Resumo da Locação ===");
            System.out.println("Veículo: " + this.veiculo.getModelo() + " (" + this.veiculo.getPlaca() + ")");
            System.out.println("Diárias: " + this.quantidadeDiarias);
            System.out.printf("Valor Total: R$ %.2f%n", calcularValorTotal());
            System.out.println("Status da Locação: " + (this.ativa ? "Ativa" : "Encerrada"));
            System.out.println("--------------------------------------------------");
        }
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public int getQuantidadeDiarias() {
        return quantidadeDiarias;
    }

    public boolean isAtiva() {
        return ativa;
    }
}