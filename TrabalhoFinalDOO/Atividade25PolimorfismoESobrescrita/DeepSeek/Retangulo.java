package TrabalhoFinalDOO.Atividade25PolimorfismoESobrescrita.DeepSeek;

// Arquivo: Retangulo.java

public class Retangulo extends FormaGeometrica {
    private double base;
    private double altura;

    public Retangulo(double base, double altura) {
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
    public String getNome() {
        return "Retângulo";
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }
}