package TrabalhoFinalDOO.Atividade20RelacionamentosEntreClassesEUML.ChatGPT;

public class Veiculo {
    private String placa;
    private String modelo;
    private String proprietario;

    public Veiculo(String placa, String modelo, String proprietario) {
        this.placa = placa;
        this.modelo = modelo;
        this.proprietario = proprietario;
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public String getProprietario() {
        return proprietario;
    }

    public void exibirDados() {
        System.out.println("Placa: " + placa);
        System.out.println("Modelo: " + modelo);
        System.out.println("Proprietário: " + proprietario);
    }
}