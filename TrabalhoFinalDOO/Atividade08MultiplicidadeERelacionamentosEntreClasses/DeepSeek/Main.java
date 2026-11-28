package TrabalhoFinalDOO.Atividade08MultiplicidadeERelacionamentosEntreClasses.DeepSeek;

// Arquivo: Main.java

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Veiculo> veiculos = new ArrayList<Veiculo>();

        veiculos.add(new Carro("Fiat Uno", 450.0, 40.0));
        veiculos.add(new Motocicleta("Honda CG 160", 300.0, 10.0));
        veiculos.add(new Carro("Toyota Corolla", 600.0, 45.0));
        veiculos.add(new Motocicleta("Yamaha Fazer 250", 250.0, 8.0));

        System.out.println("=== Demonstrando polimorfismo ===");
        System.out.println();

        for (int i = 0; i < veiculos.size(); i++) {
            Veiculo veiculoAtual = veiculos.get(i);
            veiculoAtual.apresentarDados();
        }
    }
}