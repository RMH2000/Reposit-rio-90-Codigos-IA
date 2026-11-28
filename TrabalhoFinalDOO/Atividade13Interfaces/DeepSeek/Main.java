package TrabalhoFinalDOO.Atividade13Interfaces.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Ana Silva", 6.0);
        Aluno aluno2 = new Aluno("Bruno Souza", 6.0);
        Aluno aluno3 = new Aluno("Carla Dias", 6.0);

        System.out.println("=== Adicionando notas ===");
        aluno1.adicionarNota(7.5);
        aluno1.adicionarNota(8.0);
        aluno1.adicionarNota(6.5);

        aluno2.adicionarNota(4.0);
        aluno2.adicionarNota(5.5);
        aluno2.adicionarNota(3.0);

        aluno3.adicionarNota(10.0);
        aluno3.adicionarNota(9.0);
        aluno3.adicionarNota(11.0);
        aluno3.adicionarNota(-1.0);

        System.out.println();

        System.out.println("=== Boletins ===");
        aluno1.exibirBoletim();
        aluno2.exibirBoletim();
        aluno3.exibirBoletim();
    }
}