package TrabalhoFinalDOO.Atividade08MultiplicidadeERelacionamentosEntreClasses.ChatGPT;

public class Motocicleta extends Veiculo {

    public Motocicleta(String modelo, double distanciaPercorrida, double combustivelGasto) {
        super(modelo, distanciaPercorrida, combustivelGasto);
    }

    @Override
    public double calcularConsumo() {
        return super.calcularConsumo() * 1.2;
    }
}