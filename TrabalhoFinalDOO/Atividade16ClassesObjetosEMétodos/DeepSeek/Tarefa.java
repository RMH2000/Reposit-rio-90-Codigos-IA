package TrabalhoFinalDOO.Atividade16ClassesObjetosEMétodos.DeepSeek;

// Arquivo: Tarefa.java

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
        System.out.println("Estado atual: " + consultarEstado());
        System.out.println();
    }

    public void marcarComoConcluida() {
        if (concluida) {
            System.out.println("A tarefa \"" + titulo + "\" já está concluída.");
            return;
        }

        concluida = true;
        System.out.println("Tarefa \"" + titulo + "\" marcada como concluída.");
    }

    public void reabrir() {
        if (!concluida) {
            System.out.println("A tarefa \"" + titulo + "\" já está aberta.");
            return;
        }

        concluida = false;
        System.out.println("Tarefa \"" + titulo + "\" reaberta.");
    }

    public String consultarEstado() {
        if (concluida) {
            return "Concluída";
        } else {
            return "Aberta";
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean estaConcluida() {
        return concluida;
    }
}