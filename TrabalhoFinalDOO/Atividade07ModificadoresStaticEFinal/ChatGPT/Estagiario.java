package TrabalhoFinalDOO.Atividade07ModificadoresStaticEFinal.ChatGPT;

public class Estagiario extends Funcionario {
    private int horasTrabalho;
    private String curso;

    public Estagiario(String nome, double salarioBase, int horasTrabalho, String curso) {
        super(nome, salarioBase);
        this.horasTrabalho = horasTrabalho;
        this.curso = curso;
    }

    @Override
    public void apresentarDados() {
        System.out.println("=== ESTAGIÁRIO ===");
        super.apresentarDados();
        System.out.println("Horas de trabalho: " + horasTrabalho);
        System.out.println("Curso: " + curso);
    }
}