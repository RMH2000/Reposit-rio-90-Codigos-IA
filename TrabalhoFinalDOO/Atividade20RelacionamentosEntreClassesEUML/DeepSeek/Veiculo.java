package TrabalhoFinalDOO.Atividade20RelacionamentosEntreClassesEUML.DeepSeek;

// Veiculo.java
public class Veiculo {
    private String placa;
    private String modelo;
    private String proprietario;

    public Veiculo(String placa, String modelo, String proprietario) {
        this.placa = placa;
        this.modelo = modelo;
        this.proprietario = proprietario;
    }

    public String getPlaca() { return placa; }
    public String getModelo() { return modelo; }
    public String getProprietario() { return proprietario; }

    public void exibirInformacoes() {
        System.out.println("Placa: " + placa);
        System.out.println("Modelo: " + modelo);
        System.out.println("Proprietário: " + proprietario);
        System.out.println();
    }
}