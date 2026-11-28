package TrabalhoFinalDOO.Atividade30TratamentoDeExceções.Gemini;

public class Veiculo {
    private String modelo;
    private String placa;
    private double precoDiaria;
    private boolean disponivel;

    public Veiculo(String modelo, String placa, double precoDiaria) {
        this.modelo = modelo;
        this.placa = placa;
        this.precoDiaria = precoDiaria;
        this.disponivel = true;
    }

    public void exibirInformacoes() {
        String status = this.disponivel ? "Disponível" : "Indisponível (Alugado)";
        System.out.printf("Modelo: %s | Placa: %s | Diária: R$ %.2f | Status: %s%n",
                this.modelo, this.placa, this.precoDiaria, status);
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getPrecoDiaria() {
        return precoDiaria;
    }

    public void setPrecoDiaria(double precoDiaria) {
        this.precoDiaria = precoDiaria;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
}