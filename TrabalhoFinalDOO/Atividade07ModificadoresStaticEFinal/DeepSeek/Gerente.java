package TrabalhoFinalDOO.Atividade07ModificadoresStaticEFinal.DeepSeek;

// Arquivo: Gerente.java

public class Gerente extends Funcionario {
    private double bonus;

    public Gerente(String nome, double salarioBase, double bonus) {
        super(nome, salarioBase);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public double calcularSalarioTotal() {
        return salarioBase + bonus;
    }

    @Override
    public void apresentarDados() {
        System.out.println("=== Gerente ===");
        super.apresentarDados();
        System.out.println("Bônus: R$ " + bonus);
        System.out.println("Salário total: R$ " + calcularSalarioTotal());
        System.out.println();
    }
}
