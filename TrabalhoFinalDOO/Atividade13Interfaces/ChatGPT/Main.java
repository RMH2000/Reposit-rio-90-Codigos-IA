package TrabalhoFinalDOO.Atividade13Interfaces.ChatGPT;

public class Main {
    public static void main(String[] args) {

        Aluno aluno1 = new Aluno("João Silva");
        Aluno aluno2 = new Aluno("Maria Souza");
        Aluno aluno3 = new Aluno("Pedro Santos");

        // Adicionando notas do primeiro aluno
        aluno1.adicionarNota(8.5);
        aluno1.adicionarNota(7.0);
        aluno1.adicionarNota(9.0);

        // Adicionando notas do segundo aluno
        aluno2.adicionarNota(5.0);
        aluno2.adicionarNota(4.5);
        aluno2.adicionarNota(6.0);

        // Adicionando notas do terceiro aluno
        aluno3.adicionarNota(6.0);
        aluno3.adicionarNota(6.0);
        aluno3.adicionarNota(6.0);

        // Exibindo boletins
        aluno1.exibirInformacoes();

        System.out.println();

        aluno2.exibirInformacoes();

        System.out.println();

        aluno3.exibirInformacoes();
    }
}