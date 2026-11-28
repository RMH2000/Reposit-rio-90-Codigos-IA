package TrabalhoFinalDOO.Atividade10PolimorfismoESobrescrita.ChatGPT;

public class Circulo extends FormaGeometrica {
    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }
}