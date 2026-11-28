package TrabalhoFinalDOO.Atividade25PolimorfismoESobrescrita.Gemini;

public class FormaGeometrica {
    protected String nome;

    public FormaGeometrica(String nome) {
        this.nome = nome;
    }

    public double calcularArea() {
        return 0.0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}