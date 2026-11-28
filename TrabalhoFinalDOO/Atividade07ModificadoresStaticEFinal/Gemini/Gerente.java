package TrabalhoFinalDOO.Atividade07ModificadoresStaticEFinal.Gemini;

public class Gerente extends Funcionario {
    private String departamento;
    private double bonus;

    public Gerente(String nome, double salarioBase, String departamento, double bonus) {
        super(nome, salarioBase);
        this.departamento = departamento;
        this.bonus = bonus;
    }

    public double calcularSalarioTotal() {
        return this.salarioBase + this.bonus;
    }

    @Override
    public void apresentarDados() {
        System.out.println("=== Dados do Gerente ===");
        super.apresentarDados();
        System.out.println("Departamento: " + this.departamento);
        System.out.printf("Bônus: R$ %.2f%n", this.bonus);
        System.out.printf("Salário Total: R$ %.2f%n", calcularSalarioTotal());
        System.out.println("--------------------------------");
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
}