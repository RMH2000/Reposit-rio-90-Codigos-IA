package TrabalhoFinalDOO.Atividade08MultiplicidadeERelacionamentosEntreClasses.ChatGPT;

public class Carro extends Veiculo {

    public Carro(String modelo, double distanciaPercorrida, double combustivelGasto) {
        super(modelo, distanciaPercorrida, combustivelGasto);
    }

    @Override
    public double calcularConsumo() {
        return super.calcularConsumo() * 0.9;
    }
}