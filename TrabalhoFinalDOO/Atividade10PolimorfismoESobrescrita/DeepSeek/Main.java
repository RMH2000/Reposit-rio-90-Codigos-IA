package TrabalhoFinalDOO.Atividade10PolimorfismoESobrescrita.DeepSeek;

// Arquivo: Main.java

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<FormaGeometrica> formas = new ArrayList<FormaGeometrica>();

        formas.add(new Circulo(5.0));
        formas.add(new Retangulo(4.0, 6.0));
        formas.add(new Triangulo(8.0, 3.0));
        formas.add(new Circulo(2.5));
        formas.add(new Retangulo(10.0, 2.5));

        System.out.println("=== Cálculo de áreas geométricas ===");
        System.out.println();

        for (int i = 0; i < formas.size(); i++) {
            FormaGeometrica formaAtual = formas.get(i);
            formaAtual.apresentarDados();
        }
    }
}