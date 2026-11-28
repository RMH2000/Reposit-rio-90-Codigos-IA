package TrabalhoFinalDOO.Atividade08MultiplicidadeERelacionamentosEntreClasses.Gemini;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Veiculo> frota = new ArrayList<>();

        frota.add(new Carro("Onix 1.0", "ABC-1234", 13.5, true));
        frota.add(new Carro("Corolla 2.0", "DEF-5678", 11.0, false));
        frota.add(new Motocicleta("CG 160 Titan", "GHI-9012", 35.0, false));
        frota.add(new Motocicleta("Fazer 250", "JKL-3456", 28.0, true));

        double distanciaViagem = 150.0;

        System.out.printf("=== Cálculo de Consumo para %.1f km ===%n", distanciaViagem);
        for (Veiculo veiculo : frota) {
            double litrosGastos = veiculo.calcularConsumo(distanciaViagem);
            System.out.printf("Veículo: %s (%s) | Consumo estimado: %.2f litros%n",
                    veiculo.getModelo(), veiculo.getPlaca(), litrosGastos);
        }
    }
}