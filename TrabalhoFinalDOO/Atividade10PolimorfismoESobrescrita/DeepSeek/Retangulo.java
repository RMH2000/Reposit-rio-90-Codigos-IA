package TrabalhoFinalDOO.Atividade10PolimorfismoESobrescrita.DeepSeek;

// Arquivo: Retangulo.java

public class Retangulo extends FormaGeometrica {
    private double base;
    private double altura;

    public Retangulo(double base, double altura) {
        super("Retângulo");
        this.base = base;
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }

    @Override
    public void apresentarDados() {
        System.out.println("Forma: " + nome);
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
        System.out.println("Área: " + calcularArea());
        System.out.println();
    }
}