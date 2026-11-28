package TrabalhoFinalDOO.Atividade06Herança.Gemini;

import java.util.ArrayList;

public class Disciplina {
    private String nome;
    private String codigo;
    private Professor professor;
    private ArrayList<Aluno> alunos;

    public Disciplina(String nome, String codigo) {
        this.nome = nome;
        this.codigo = codigo;
        this.alunos = new ArrayList<>();
    }

    public void matricularAluno(Aluno aluno) {
        if (aluno != null && !this.alunos.contains(aluno)) {
            this.alunos.add(aluno);
        }
    }

    public void listarParticipantes() {
        System.out.println("=== Disciplina: " + this.nome + " (" + this.codigo + ") ===");
        if (this.professor != null) {
            System.out.println("Professor Responsável: " + this.professor.getNome() + " (Titulação: " + this.professor.getTitulacao() + ")");
        } else {
            System.out.println("Professor Responsável: Não atribuído");
        }
        System.out.println("Alunos Matriculados (" + this.alunos.size() + "):");
        if (this.alunos.isEmpty()) {
            System.out.println("Nenhum aluno matriculado.");
        } else {
            for (Aluno aluno : this.alunos) {
                aluno.exibirInformacoes();
            }
        }
        System.out.println("--------------------------------------------------");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public ArrayList<Aluno> getAlunos() {
        return alunos;
    }
}