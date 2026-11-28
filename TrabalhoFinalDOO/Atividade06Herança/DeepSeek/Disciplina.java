package TrabalhoFinalDOO.Atividade06Herança.DeepSeek;

import java.util.ArrayList;

public class Disciplina {
    private String nome;
    private String codigo;
    private Professor professor;
    private ArrayList<Aluno> alunos;

    public Disciplina(String nome, String codigo) {
        this.nome = nome;
        this.codigo = codigo;
        this.alunos = new ArrayList<Aluno>();
    }

    public String getNome() { return nome; }
    public String getCodigo() { return codigo; }

    public void setProfessor(Professor professor) {
        this.professor = professor;
        if (professor != null) {
            professor.adicionarDisciplina(this);
        }
    }

    public Professor getProfessor() { return professor; }

    public void matricularAluno(Aluno aluno) {
        if (aluno == null) {
            System.out.println("Aluno inválido.");
            return;
        }
        if (alunos.contains(aluno)) {
            System.out.println("Aluno " + aluno.getNome() + " já está matriculado.");
            return;
        }
        alunos.add(aluno);
        System.out.println("Aluno " + aluno.getNome() + " matriculado em " + nome + ".");
    }

    public void listarParticipantes() {
        System.out.println("Disciplina: " + nome + " (" + codigo + ")");
        if (professor != null) {
            System.out.println("Professor: " + professor.getNome());
        } else {
            System.out.println("Professor: não definido");
        }
        System.out.println("Alunos matriculados: " + alunos.size());
        for (int i = 0; i < alunos.size(); i++) {
            alunos.get(i).exibirInformacoes();
        }
        System.out.println();
    }
}