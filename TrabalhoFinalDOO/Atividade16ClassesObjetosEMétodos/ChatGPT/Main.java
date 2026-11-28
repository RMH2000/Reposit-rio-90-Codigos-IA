package TrabalhoFinalDOO.Atividade16ClassesObjetosEMétodos.ChatGPT;

public class Main {
    public static void main(String[] args) {

        Tarefa tarefa1 = new Tarefa("Estudar Java", "Revisar conceitos de orientação a objetos.");
        Tarefa tarefa2 = new Tarefa("Fazer exercícios", "Resolver exercícios de programação.");
        Tarefa tarefa3 = new Tarefa("Entregar trabalho", "Finalizar e enviar o trabalho de DOO.");
        Tarefa tarefa4 = new Tarefa("Organizar materiais", "Organizar arquivos e anotações da faculdade.");

        System.out.println("=== TAREFAS INICIAIS ===");

        tarefa1.exibirInformacoes();
        tarefa2.exibirInformacoes();
        tarefa3.exibirInformacoes();
        tarefa4.exibirInformacoes();

        System.out.println("=== CONCLUINDO TAREFAS ===");

        tarefa1.marcarConcluida();
        tarefa3.marcarConcluida();

        System.out.println("\n=== CONSULTANDO ESTADOS ===");

        System.out.println("Tarefa 1 concluída: " + tarefa1.consultarEstado());
        System.out.println("Tarefa 2 concluída: " + tarefa2.consultarEstado());
        System.out.println("Tarefa 3 concluída: " + tarefa3.consultarEstado());
        System.out.println("Tarefa 4 concluída: " + tarefa4.consultarEstado());

        System.out.println("\n=== REABRINDO TAREFA ===");

        tarefa1.reabrirTarefa();

        System.out.println("\n=== ESTADO FINAL DAS TAREFAS ===");

        tarefa1.exibirInformacoes();
        tarefa2.exibirInformacoes();
        tarefa3.exibirInformacoes();
        tarefa4.exibirInformacoes();
    }
}