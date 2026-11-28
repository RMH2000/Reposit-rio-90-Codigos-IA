package TrabalhoFinalDOO.Atividade16ClassesObjetosEMétodos.ChatGPT;

public class Tarefa {
    private String titulo;
    private String descricao;
    private boolean concluida;

    public Tarefa(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.concluida = false;
    }

    public void exibirInformacoes() {
        System.out.println("Título: " + titulo);
        System.out.println("Descrição: " + descricao);
        System.out.println("Concluída: " + consultarEstado());
        System.out.println("-------------------------");
    }

    public void marcarConcluida() {
        concluida = true;
        System.out.println("Tarefa marcada como concluída: " + titulo);
    }

    public void reabrirTarefa() {
        concluida = false;
        System.out.println("Tarefa reaberta: " + titulo);
    }

    public boolean consultarEstado() {
        return concluida;
    }
}