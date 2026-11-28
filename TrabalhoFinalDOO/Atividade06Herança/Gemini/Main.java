package TrabalhoFinalDOO.Atividade06Herança.Gemini;

public class Main {
    public static void main(String[] args) {
        Professor professor1 = new Professor("Ricardo Almeida", "Doutor em Ciência da Computação");

        Disciplina disciplina1 = new Disciplina("Programação Orientada a Objetos", "SI201");
        Disciplina disciplina2 = new Disciplina("Estrutura de Dados", "SI202");

        professor1.adicionarDisciplina(disciplina1);
        professor1.adicionarDisciplina(disciplina2);

        Aluno aluno1 = new Aluno("Lucas Ferreira", "2026001");
        Aluno aluno2 = new Aluno("Mariana Costa", "2026002");
        Aluno aluno3 = new Aluno("Gabriel Santos", "2026003");

        disciplina1.matricularAluno(aluno1);
        disciplina1.matricularAluno(aluno2);

        disciplina2.matricularAluno(aluno2);
        disciplina2.matricularAluno(aluno3);

        professor1.listarDisciplinasMinistradas();

        disciplina1.listarParticipantes();
        disciplina2.listarParticipantes();
    }
}