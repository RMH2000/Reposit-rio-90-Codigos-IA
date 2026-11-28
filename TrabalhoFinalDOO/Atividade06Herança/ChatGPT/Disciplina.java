package TrabalhoFinalDOO.Atividade06Herança.ChatGPT;

import java.util.ArrayList;

public class Disciplina {
    private String nome;
    private Professor professor;
    private ArrayList<Aluno> alunos;

    public Disciplina(String nome, Professor professor) {
        this.nome = nome;
        this.professor = professor;
        this.alunos = new ArrayList<>();

        professor.adicionarDisciplina(this);
    }

    public void matricularAluno(Aluno aluno) {
        if (!alunos.contains(aluno)) {
            alunos.add(aluno);
            System.out.println("Aluno matriculado em " + nome + ": " + aluno.getNome());
        } else {
            System.out.println("Aluno já está matriculado nesta disciplina.");
        }
    }

    public void listarParticipantes() {
        System.out.println("\nDisciplina: " + nome);
        System.out.println("Professor: " + professor.getNome());
        System.out.println("Alunos matriculados:");

        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno matriculado.");
        }

        for (Aluno aluno : alunos) {
            System.out.println(aluno.getNome());
        }
    }

    public String getNome() {
        return nome;
    }
}
