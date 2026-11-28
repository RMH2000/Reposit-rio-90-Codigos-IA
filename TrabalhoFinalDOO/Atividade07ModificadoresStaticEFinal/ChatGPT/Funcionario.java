package TrabalhoFinalDOO.Atividade07ModificadoresStaticEFinal.ChatGPT;

public class Funcionario {
    private String nome;
    private double salarioBase;

    public Funcionario(String nome, double salarioBase) {
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    public String getNome() {
        return nome;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void apresentarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Salário base: R$ " + salarioBase);
    }
}
