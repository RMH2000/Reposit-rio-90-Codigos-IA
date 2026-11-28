package TrabalhoFinalDOO.Atividade08MultiplicidadeERelacionamentosEntreClasses.Gemini;

public class Motocicleta extends Veiculo {
    private boolean garupa;

    public Motocicleta(String modelo, String placa, double kmPorLitro, boolean garupa) {
        super(modelo, placa, kmPorLitro);
        this.garupa = garupa;
    }

    @Override
    public double calcularConsumo(double distanciaKm) {
        double consumoBase = super.calcularConsumo(distanciaKm);
        if (this.garupa) {
            return consumoBase * 1.08;
        }
        return consumoBase;
    }

    public boolean isGarupa() {
        return garupa;
    }

    public void setGarupa(boolean garupa) {
        this.garupa = garupa;
    }
}