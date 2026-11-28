package TrabalhoFinalDOO.Atividade07ModificadoresStaticEFinal.DeepSeek;

// Arquivo: Estagiario.java

public class Estagiario extends Funcionario {
    private int horasSemanais;
    private String curso;

    public Estagiario(String nome, double salarioBase, int horasSemanais, String curso) {
        super(nome, salarioBase);
        this.horasSemanais = horasSemanais;
        this.curso = curso;
    }

    public int getHorasSemanais() {
        return horasSemanais;
    }

    public String getCurso() {
        return curso;
    }

    @Override
    public void apresentarDados() {
        System.out.println("=== Estagiário ===");
        super.apresentarDados();
        System.out.println("Curso: " + curso);
        System.out.println("Horas semanais: " + horasSemanais);
        System.out.println();
    }
}
