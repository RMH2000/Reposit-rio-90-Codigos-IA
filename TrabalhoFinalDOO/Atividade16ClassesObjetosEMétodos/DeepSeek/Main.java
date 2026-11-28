package TrabalhoFinalDOO.Atividade16ClassesObjetosEMétodos.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        Tarefa tarefa1 = new Tarefa("Estudar Java", "Revisar os conceitos de orientação a objetos.");
        Tarefa tarefa2 = new Tarefa("Fazer exercícios", "Resolver a lista de exercícios da disciplina.");
        Tarefa tarefa3 = new Tarefa("Organizar arquivos", "Separar os materiais de estudo por assunto.");
        Tarefa tarefa4 = new Tarefa("Entregar trabalho", "Enviar o trabalho final no prazo.");

        System.out.println("=== Informações iniciais das tarefas ===");
        tarefa1.exibirInformacoes();
        tarefa2.exibirInformacoes();
        tarefa3.exibirInformacoes();
        tarefa4.exibirInformacoes();

        System.out.println("=== Marcando tarefas como concluídas ===");
        tarefa1.marcarComoConcluida();
        tarefa3.marcarComoConcluida();
        System.out.println();

        System.out.println("=== Tentando concluir novamente a tarefa 1 ===");
        tarefa1.marcarComoConcluida();
        System.out.println();

        System.out.println("=== Consultando estado atual ===");
        System.out.println("Tarefa 1: " + tarefa1.consultarEstado());
        System.out.println("Tarefa 2: " + tarefa2.consultarEstado());
        System.out.println("Tarefa 3: " + tarefa3.consultarEstado());
        System.out.println("Tarefa 4: " + tarefa4.consultarEstado());
        System.out.println();

        System.out.println("=== Reabrindo a tarefa 3 ===");
        tarefa3.reabrir();
        System.out.println();

        System.out.println("=== Tentando reabrir a tarefa 2 ===");
        tarefa2.reabrir();
        System.out.println();

        System.out.println("=== Informações finais das tarefas ===");
        tarefa1.exibirInformacoes();
        tarefa2.exibirInformacoes();
        tarefa3.exibirInformacoes();
        tarefa4.exibirInformacoes();
    }
}