package TrabalhoFinalDOO.Atividade28Interfaces.ChatGPT;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Controlavel> dispositivos = new ArrayList<>();

        Televisao televisao = new Televisao("Samsung", 5);
        Computador computador = new Computador("Intel Core i5", 16);
        Ventilador ventilador = new Ventilador("Mondial", 2);

        dispositivos.add(televisao);
        dispositivos.add(computador);
        dispositivos.add(ventilador);

        System.out.println("=== LIGANDO TODOS OS DISPOSITIVOS ===");

        for (Controlavel dispositivo : dispositivos) {
            dispositivo.ligar();
        }

        System.out.println("\n=== FUNCIONAMENTO INDIVIDUAL ===");

        televisao.mudarCanal(10);

        computador.apresentarInformacoes();

        ventilador.alterarVelocidade(3);

        System.out.println("\n=== DESLIGANDO TODOS OS DISPOSITIVOS ===");

        for (Controlavel dispositivo : dispositivos) {
            dispositivo.desligar();
        }
    }
}