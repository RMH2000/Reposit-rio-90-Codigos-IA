package TrabalhoFinalDOO.Atividade25PolimorfismoESobrescrita.DeepSeek;

// Arquivo: Main.java

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Circulo circulo1 = new Circulo(5.0);
        Circulo circulo2 = new Circulo(2.5);
        Retangulo retangulo1 = new Retangulo(10.0, 4.0);
        Retangulo retangulo2 = new Retangulo(7.0, 3.5);
        Triangulo triangulo1 = new Triangulo(8.0, 6.0);
        Triangulo triangulo2 = new Triangulo(5.0, 2.0);

        ArrayList<FormaGeometrica> formas = new ArrayList<FormaGeometrica>();
        formas.add(circulo1);
        formas.add(circulo2);
        formas.add(retangulo1);
        formas.add(retangulo2);
        formas.add(triangulo1);
        formas.add(triangulo2);

        System.out.println("=== Cálculo de áreas com polimorfismo ===");

        for (int i = 0; i < formas.size(); i++) {
            FormaGeometrica formaAtual = formas.get(i);

            System.out.println("Forma " + (i + 1) + ": " + formaAtual.getNome());
            System.out.println("Área: " + String.format("%.2f", formaAtual.calcularArea()));
            System.out.println();
        }

        double somaDasAreas = 0;

        for (int i = 0; i < formas.size(); i++) {
            somaDasAreas = somaDasAreas + formas.get(i).calcularArea();
        }

        System.out.println("Soma das áreas de todas as formas: "
                + String.format("%.2f", somaDasAreas));
    }
}