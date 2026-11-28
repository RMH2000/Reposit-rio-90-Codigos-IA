package TrabalhoFinalDOO.Atividade10PolimorfismoESobrescrita.DeepSeek;

// Arquivo: FormaGeometrica.java

public abstract class FormaGeometrica {
    protected String nome;

    public FormaGeometrica(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public abstract double calcularArea();

    public void apresentarDados() {
        System.out.println("Forma: " + nome);
        System.out.println("Área: " + calcularArea());
        System.out.println();
    }
}