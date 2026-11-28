package TrabalhoFinalDOO.Atividade10PolimorfismoESobrescrita.DeepSeek;

// Arquivo: Circulo.java

public class Circulo extends FormaGeometrica {
    private double raio;

    public Circulo(double raio) {
        super("Círculo");
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    @Override
    public double calcularArea() {
        return 3.14159 * raio * raio;
    }

    @Override
    public void apresentarDados() {
        System.out.println("Forma: " + nome);
        System.out.println("Raio: " + raio);
        System.out.println("Área: " + calcularArea());
        System.out.println();
    }
}