package TrabalhoFinalDOO.Atividade25PolimorfismoESobrescrita.ChatGPT;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<FormaGeometrica> formas = new ArrayList<>();

        formas.add(new Circulo(5));
        formas.add(new Retangulo(4, 6));
        formas.add(new Triangulo(8, 3));
        formas.add(new Circulo(3));
        formas.add(new Retangulo(7, 2));

        System.out.println("=== ÁREAS DAS FORMAS GEOMÉTRICAS ===");

        for (FormaGeometrica forma : formas) {
            System.out.printf("Área: %.2f%n", forma.calcularArea());
        }
    }
}