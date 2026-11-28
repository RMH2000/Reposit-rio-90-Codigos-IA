package TrabalhoFinalDOO.Atividade07ModificadoresStaticEFinal.Gemini;

public class Estagiario extends Funcionario {
    private String instituicaoEnsino;
    private int cargaHorariaSemanal;

    public Estagiario(String nome, double salarioBase, String instituicaoEnsino, int cargaHorariaSemanal) {
        super(nome, salarioBase);
        this.instituicaoEnsino = instituicaoEnsino;
        this.cargaHorariaSemanal = cargaHorariaSemanal;
    }

    @Override
    public void apresentarDados() {
        System.out.println("=== Dados do Estagiário ===");
        super.apresentarDados();
        System.out.println("Instituição de Ensino: " + this.instituicaoEnsino);
        System.out.println("Carga Horária Semanal: " + this.cargaHorariaSemanal + " horas");
        System.out.println("--------------------------------");
    }

    public String getInstituicaoEnsino() {
        return instituicaoEnsino;
    }

    public void setInstituicaoEnsino(String instituicaoEnsino) {
        this.instituicaoEnsino = instituicaoEnsino;
    }

    public int getCargaHorariaSemanal() {
        return cargaHorariaSemanal;
    }

    public void setCargaHorariaSemanal(int cargaHorariaSemanal) {
        this.cargaHorariaSemanal = cargaHorariaSemanal;
    }
}