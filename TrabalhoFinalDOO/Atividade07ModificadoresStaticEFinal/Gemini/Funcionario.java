package TrabalhoFinalDOO.Atividade07ModificadoresStaticEFinal.Gemini;

public class Funcionario {
    protected String nome;
    protected double salarioBase;

    public Funcionario(String nome, double salarioBase) {
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    public void apresentarDados() {
        System.out.println("Nome: " + this.nome);
        System.out.printf("Salário Base: R$ %.2f%n", this.salarioBase);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }
}