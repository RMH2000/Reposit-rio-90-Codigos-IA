package TrabalhoFinalDOO.Atividade08MultiplicidadeERelacionamentosEntreClasses.DeepSeek;

// Arquivo: Carro.java

public class Carro extends Veiculo {
    public Carro(String modelo, double distanciaPercorridaKm, double litrosConsumidos) {
        super(modelo, distanciaPercorridaKm, litrosConsumidos);
    }

    @Override
    public double calcularConsumo() {
        if (litrosConsumidos <= 0) {
            return 0;
        }

        return distanciaPercorridaKm / litrosConsumidos;
    }
}