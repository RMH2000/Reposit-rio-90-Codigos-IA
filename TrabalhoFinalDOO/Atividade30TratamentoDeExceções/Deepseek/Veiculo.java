package TrabalhoFinalDOO.Atividade30TratamentoDeExceções.Deepseek;

// Arquivo: Veiculo.java

public class Veiculo {
    private String modelo;
    private String placa;
    private double precoDaDiaria;
    private boolean disponivel;

    public Veiculo(String modelo, String placa, double precoDaDiaria) {
        this.modelo = modelo;
        this.placa = placa;
        this.precoDaDiaria = precoDaDiaria;
        this.disponivel = true;
    }

    public String getModelo() {
        return modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public double getPrecoDaDiaria() {
        return precoDaDiaria;
    }

    public boolean estaDisponivel() {
        return disponivel;
    }

    public void ocupar() {
        this.disponivel = false;
    }

    public void liberar() {
        this.disponivel = true;
    }

    public void exibirInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Placa: " + placa);
        System.out.println("Preço da diária: R$ " + String.format("%.2f", precoDaDiaria));
        System.out.println("Disponível: " + (disponivel ? "sim" : "não"));
        System.out.println();
    }
}