package TrabalhoFinalDOO.Atividade25PolimorfismoESobrescrita.Gemini;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<FormaGeometrica> formas = new ArrayList<>();

        formas.add(new Circulo(4.0));
        formas.add(new Retangulo(5.0, 3.0));
        formas.add(new Triangulo(6.0, 4.0));
        formas.add(new Circulo(2.5));

        System.out.println("=== Áreas das Formas Geométricas ===");
        for (FormaGeometrica forma : formas) {
            System.out.printf("Forma: %s | Área calculada: %.2f%n", forma.getNome(), forma.calcularArea());
        }
    }
}