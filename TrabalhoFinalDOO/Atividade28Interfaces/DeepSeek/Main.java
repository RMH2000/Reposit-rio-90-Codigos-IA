package TrabalhoFinalDOO.Atividade28Interfaces.DeepSeek;

// Arquivo: Main.java

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Televisao televisao = new Televisao("Samsung", 55);
        Computador computador = new Computador("Dell Inspiron", "Windows 11", 16);
        Ventilador ventilador = new Ventilador("Arno");

        ArrayList<Controlavel> dispositivos = new ArrayList<Controlavel>();
        dispositivos.add(televisao);
        dispositivos.add(computador);
        dispositivos.add(ventilador);

        System.out.println("=== Estado inicial dos dispositivos ===");
        televisao.exibirInformacoes();
        computador.exibirInformacoes();
        ventilador.exibirInformacoes();

        System.out.println("=== Funcionamento individual de cada dispositivo ===");

        System.out.println("--- Televisão ---");
        televisao.ligar();
        televisao.trocarCanal(7);
        televisao.desligar();
        System.out.println();

        System.out.println("--- Computador ---");
        computador.ligar();
        computador.executarPrograma("Editor de Texto");
        computador.desligar();
        System.out.println();

        System.out.println("--- Ventilador ---");
        ventilador.ligar();
        ventilador.alterarVelocidade(3);
        ventilador.desligar();
        System.out.println();

        System.out.println("=== Ligando todos os dispositivos ===");

        for (int i = 0; i < dispositivos.size(); i++) {
            dispositivos.get(i).ligar();
        }

        System.out.println();

        System.out.println("=== Estado após ligar todos ===");
        televisao.exibirInformacoes();
        computador.exibirInformacoes();
        ventilador.exibirInformacoes();

        System.out.println("=== Tentando ligar novamente todos os dispositivos ===");

        for (int i = 0; i < dispositivos.size(); i++) {
            dispositivos.get(i).ligar();
        }

        System.out.println();

        System.out.println("=== Desligando todos os dispositivos ===");

        for (int i = 0; i < dispositivos.size(); i++) {
            dispositivos.get(i).desligar();
        }

        System.out.println();

        System.out.println("=== Estado final dos dispositivos ===");
        televisao.exibirInformacoes();
        computador.exibirInformacoes();
        ventilador.exibirInformacoes();
    }
}