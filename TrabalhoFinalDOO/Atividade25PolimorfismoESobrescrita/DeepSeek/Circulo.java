package TrabalhoFinalDOO.Atividade25PolimorfismoESobrescrita.DeepSeek;

// Arquivo: Circulo.java

public class Circulo extends FormaGeometrica {
    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    @Override
    public String getNome() {
        return "Círculo";
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }
}