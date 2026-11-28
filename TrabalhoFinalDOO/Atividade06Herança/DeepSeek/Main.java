package TrabalhoFinalDOO.Atividade06Herança.DeepSeek;

public class Main {
    public static void main(String[] args) {
        Professor professor1 = new Professor("Carlos Andrade");
        Professor professor2 = new Professor("Mariana Lopes");

        Disciplina d1 = new Disciplina("Programação I", "SI101");
        Disciplina d2 = new Disciplina("Banco de Dados", "SI202");
        Disciplina d3 = new Disciplina("Estrutura de Dados", "SI203");

        d1.setProfessor(professor1);
        d2.setProfessor(professor2);
        d3.setProfessor(professor1);

        Aluno a1 = new Aluno("Ana Silva", "2024001");
        Aluno a2 = new Aluno("Bruno Souza", "2024002");
        Aluno a3 = new Aluno("Carla Dias", "2024003");

        d1.matricularAluno(a1);
        d1.matricularAluno(a2);
        d1.matricularAluno(a3);
        d2.matricularAluno(a1);
        d2.matricularAluno(a3);
        d3.matricularAluno(a2);
        d1.matricularAluno(a1); // duplicado

        System.out.println();
        d1.listarParticipantes();
        d2.listarParticipantes();
        d3.listarParticipantes();

        professor1.listarDisciplinas();
    }
}