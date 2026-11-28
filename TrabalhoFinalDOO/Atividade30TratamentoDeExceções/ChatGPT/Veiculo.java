package TrabalhoFinalDOO.Atividade30TratamentoDeExceções.ChatGPT;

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

    public String getModelo() {
        return modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public double getPrecoDiaria() {
        return precoDiaria;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void ocupar() {
        disponivel = false;
    }

    public void liberar() {
        disponivel = true;
    }

    public void apresentarInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Placa: " + placa);
        System.out.println("Preço da diária: R$ " + precoDiaria);
        System.out.println("Disponível: " + (disponivel ? "Sim" : "Não"));
    }
}