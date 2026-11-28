package TrabalhoFinalDOO.Atividade06Herança.Gemini;

import java.util.ArrayList;

public class Professor {
    private String nome;
    private String titulacao;
    private ArrayList<Disciplina> disciplinas;

    public Professor(String nome, String titulacao) {
        this.nome = nome;
        this.titulacao = titulacao;
        this.disciplinas = new ArrayList<>();
    }

    public void adicionarDisciplina(Disciplina disciplina) {
        if (disciplina != null && !this.disciplinas.contains(disciplina)) {
            this.disciplinas.add(disciplina);
            disciplina.setProfessor(this);
        }
    }

    public void listarDisciplinasMinistradas() {
        System.out.println("=== Disciplinas ministradas por Prof. " + this.nome + " ===");
        if (this.disciplinas.isEmpty()) {
            System.out.println("Nenhuma disciplina atribuída.");
        } else {
            for (Disciplina disciplina : this.disciplinas) {
                System.out.println("- " + disciplina.getNome() + " (" + disciplina.getCodigo() + ")");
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

    public String getTitulacao() {
        return titulacao;
    }

    public void setTitulacao(String titulacao) {
        this.titulacao = titulacao;
    }

    public ArrayList<Disciplina> getDisciplinas() {
        return disciplinas;
    }
}
