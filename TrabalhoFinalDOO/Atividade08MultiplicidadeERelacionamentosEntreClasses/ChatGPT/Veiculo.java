package TrabalhoFinalDOO.Atividade08MultiplicidadeERelacionamentosEntreClasses.ChatGPT;

public class Veiculo {
    private String modelo;
    private double distanciaPercorrida;
    private double combustivelGasto;

    public Veiculo(String modelo, double distanciaPercorrida, double combustivelGasto) {
        this.modelo = modelo;
        this.distanciaPercorrida = distanciaPercorrida;
        this.combustivelGasto = combustivelGasto;
    }

    public String getModelo() {
        return modelo;
    }

    public double calcularConsumo() {
        return distanciaPercorrida / combustivelGasto;
    }
}