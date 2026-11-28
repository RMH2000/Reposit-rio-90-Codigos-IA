package TrabalhoFinalDOO.Atividade08MultiplicidadeERelacionamentosEntreClasses.Gemini;

public class Carro extends Veiculo {
    private boolean arCondicionadoLigado;

    public Carro(String modelo, String placa, double kmPorLitro, boolean arCondicionadoLigado) {
        super(modelo, placa, kmPorLitro);
        this.arCondicionadoLigado = arCondicionadoLigado;
    }

    @Override
    public double calcularConsumo(double distanciaKm) {
        double consumoBase = super.calcularConsumo(distanciaKm);
        if (this.arCondicionadoLigado) {
            return consumoBase * 1.15;
        }
        return consumoBase;
    }

    public boolean isArCondicionadoLigado() {
        return arCondicionadoLigado;
    }

    public void setArCondicionadoLigado(boolean arCondicionadoLigado) {
        this.arCondicionadoLigado = arCondicionadoLigado;
    }
}