package TrabalhoFinalDOO.Atividade07ModificadoresStaticEFinal.ChatGPT;

public class Gerente extends Funcionario {
    private String departamento;
    private double bonus;

    public Gerente(String nome, double salarioBase, String departamento, double bonus) {
        super(nome, salarioBase);
        this.departamento = departamento;
        this.bonus = bonus;
    }

    @Override
    public void apresentarDados() {
        System.out.println("=== GERENTE ===");
        super.apresentarDados();
        System.out.println("Departamento: " + departamento);
        System.out.println("Bônus: R$ " + bonus);
        System.out.println("Salário total: R$ " + (getSalarioBase() + bonus));
    }
}
