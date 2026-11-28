package TrabalhoFinalDOO.Atividade13Interfaces.Gemini;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Beatriz Souza");
        aluno1.adicionarNota(7.5);
        aluno1.adicionarNota(8.0);
        aluno1.adicionarNota(6.5);
        aluno1.adicionarNota(9.0);

        Aluno aluno2 = new Aluno("Rafael Mendes");
        aluno2.adicionarNota(5.0);
        aluno2.adicionarNota(4.5);
        aluno2.adicionarNota(6.0);
        aluno2.adicionarNota(5.5);

        aluno1.exibirBoletim();
        aluno2.exibirBoletim();
    }
}