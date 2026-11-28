package TrabalhoFinalDOO.Atividade20RelacionamentosEntreClassesEUML.Gemini;

public class Veiculo {
    private String placa;
    private String modelo;
    private String proprietario;

    public Veiculo(String placa, String modelo, String proprietario) {
        this.placa = placa;
        this.modelo = modelo;
        this.proprietario = proprietario;
    }

    public void exibirInformacoes() {
        System.out.println("Placa: " + this.placa + " | Modelo: " + this.modelo + " | Proprietário: " + this.proprietario);
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getProprietario() {
        return proprietario;
    }

    public void setProprietario(String proprietario) {
        this.proprietario = proprietario;
    }
}