package TrabalhoFinalDOO.Atividade16ClassesObjetosEMétodos.Gemini;

public class Main {
    public static void main(String[] args) {
        Tarefa tarefa1 = new Tarefa("Estudar Orientação a Objetos", "Revisar conceitos de classes, atributos e métodos em Java.");
        Tarefa tarefa2 = new Tarefa("Fazer Lista de Exercícios", "Resolver os exercícios de programação da disciplina de Algoritmos.");
        Tarefa tarefa3 = new Tarefa("Preparar Apresentação", "Criar slides sobre arquitetura de computadores.");
        Tarefa tarefa4 = new Tarefa("Organizar Repositório", "Subir os códigos da semana no GitHub.");

        tarefa1.marcarComoConcluida();
        tarefa3.marcarComoConcluida();

        System.out.println("=== Lista de Tarefas ===");
        tarefa1.exibirInformacoes();
        tarefa2.exibirInformacoes();
        tarefa3.exibirInformacoes();
        tarefa4.exibirInformacoes();

        tarefa3.reabrirTarefa();
        System.out.println("Após reabrir a tarefa '" + tarefa3.getTitulo() + "':");
        System.out.println("Novo estado: " + tarefa3.consultarEstadoAtual());
        System.out.println("--------------------------------");
        tarefa3.exibirInformacoes();
    }
}