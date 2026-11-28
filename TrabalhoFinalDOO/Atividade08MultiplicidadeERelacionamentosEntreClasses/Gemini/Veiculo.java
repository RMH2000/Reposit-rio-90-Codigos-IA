package TrabalhoFinalDOO.Atividade08MultiplicidadeERelacionamentosEntreClasses.Gemini;

public class Veiculo {
    protected String modelo;
    protected String placa;
    protected double kmPorLitro;

    public Veiculo(String modelo, String placa, double kmPorLitro) {
        this.modelo = modelo;
        this.placa = placa;
        this.kmPorLitro = kmPorLitro;
    }

    public double calcularConsumo(double distanciaKm) {
        if (this.kmPorLitro <= 0) {
            return 0.0;
        }
        return distanciaKm / this.kmPorLitro;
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

    public double getKmPorLitro() {
        return kmPorLitro;
    }

    public void setKmPorLitro(double kmPorLitro) {
        this.kmPorLitro = kmPorLitro;
    }
}