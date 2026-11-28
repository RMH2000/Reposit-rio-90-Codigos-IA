package TrabalhoFinalDOO.Atividade10PolimorfismoESobrescrita.ChatGPT;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<FormaGeometrica> formas = new ArrayList<>();

        formas.add(new Circulo(5));
        formas.add(new Retangulo(10, 4));
        formas.add(new Triangulo(6, 8));

        System.out.println("=== ÁREAS DAS FORMAS GEOMÉTRICAS ===");

        for (FormaGeometrica forma : formas) {
            System.out.printf("Área: %.2f%n", forma.calcularArea());
        }
    }
}