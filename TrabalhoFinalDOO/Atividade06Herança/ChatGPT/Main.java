package TrabalhoFinalDOO.Atividade06Herança.ChatGPT;

public class Main {
    public static void main(String[] args) {

        // Criando professores
        Professor professor1 = new Professor("Carlos Silva", "Programação");
        Professor professor2 = new Professor("Ana Souza", "Matemática");

        // Criando disciplinas
        Disciplina disciplina1 = new Disciplina("Programação Orientada a Objetos", professor1);
        Disciplina disciplina2 = new Disciplina("Estrutura de Dados", professor1);
        Disciplina disciplina3 = new Disciplina("Cálculo", professor2);

        // Criando alunos
        Aluno aluno1 = new Aluno("João", "2026001");
        Aluno aluno2 = new Aluno("Maria", "2026002");
        Aluno aluno3 = new Aluno("Pedro", "2026003");
        Aluno aluno4 = new Aluno("Lucas", "2026004");

        // Matriculando alunos
        disciplina1.matricularAluno(aluno1);
        disciplina1.matricularAluno(aluno2);
        disciplina1.matricularAluno(aluno3);

        disciplina2.matricularAluno(aluno1);
        disciplina2.matricularAluno(aluno4);

        disciplina3.matricularAluno(aluno2);
        disciplina3.matricularAluno(aluno3);

        // Listando disciplinas dos professores
        System.out.println("\n=== DISCIPLINAS DOS PROFESSORES ===");

        professor1.listarDisciplinas();
        professor2.listarDisciplinas();

        // Listando participantes das disciplinas
        System.out.println("\n=== PARTICIPANTES DAS DISCIPLINAS ===");

        disciplina1.listarParticipantes();
        disciplina2.listarParticipantes();
        disciplina3.listarParticipantes();
    }
}