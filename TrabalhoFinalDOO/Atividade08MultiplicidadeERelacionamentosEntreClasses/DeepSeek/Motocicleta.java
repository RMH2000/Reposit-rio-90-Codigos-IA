package TrabalhoFinalDOO.Atividade08MultiplicidadeERelacionamentosEntreClasses.DeepSeek;

// Arquivo: Motocicleta.java

public class Motocicleta extends Veiculo {
    public Motocicleta(String modelo, double distanciaPercorridaKm, double litrosConsumidos) {
        super(modelo, distanciaPercorridaKm, litrosConsumidos);
    }

    @Override
    public double calcularConsumo() {
        if (litrosConsumidos <= 0) {
            return 0;
        }

        return (distanciaPercorridaKm / litrosConsumidos) * 1.10;
    }
}