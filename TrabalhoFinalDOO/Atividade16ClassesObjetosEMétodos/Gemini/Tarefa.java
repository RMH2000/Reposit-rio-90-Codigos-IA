package TrabalhoFinalDOO.Atividade16ClassesObjetosEMétodos.Gemini;

public class Tarefa {
    private String titulo;
    private String descricao;
    private boolean concluida;

    public Tarefa(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.concluida = false;
    }

    public void marcarComoConcluida() {
        this.concluida = true;
    }

    public void reabrirTarefa() {
        this.concluida = false;
    }

    public String consultarEstadoAtual() {
        return this.concluida ? "Concluída" : "Pendente";
    }

    public void exibirInformacoes() {
        System.out.println("Título: " + this.titulo);
        System.out.println("Descrição: " + this.descricao);
        System.out.println("Estado atual: " + consultarEstadoAtual());
        System.out.println("--------------------------------");
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isConcluida() {
        return concluida;
    }
}