package TrabalhoFinalDOO.Atividade10PolimorfismoESobrescrita.Gemini;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<FormaGeometrica> formas = new ArrayList<>();

        formas.add(new Circulo(5.0));
        formas.add(new Retangulo(4.0, 6.0));
        formas.add(new Triangulo(3.0, 8.0));

        System.out.println("=== Cálculo de Áreas Geométricas ===");
        for (FormaGeometrica forma : formas) {
            System.out.printf("Forma: %s | Área: %.2f%n", forma.getNome(), forma.calcularArea());
        }
    }
}