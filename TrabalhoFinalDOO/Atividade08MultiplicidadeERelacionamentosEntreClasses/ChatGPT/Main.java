package TrabalhoFinalDOO.Atividade08MultiplicidadeERelacionamentosEntreClasses.ChatGPT;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Veiculo> veiculos = new ArrayList<>();

        veiculos.add(new Carro("Honda Civic", 300, 30));
        veiculos.add(new Carro("Toyota Corolla", 400, 40));

        veiculos.add(new Motocicleta("Honda CG 160", 200, 10));
        veiculos.add(new Motocicleta("Yamaha Fazer", 250, 10));

        System.out.println("=== CONSUMO DOS VEÍCULOS ===");

        for (Veiculo veiculo : veiculos) {
            System.out.println("Modelo: " + veiculo.getModelo());
            System.out.printf("Consumo: %.2f km/l%n", veiculo.calcularConsumo());
            System.out.println("-------------------------");
        }
    }
}