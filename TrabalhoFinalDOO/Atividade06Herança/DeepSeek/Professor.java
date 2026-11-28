package TrabalhoFinalDOO.Atividade06Herança.DeepSeek;

import java.util.ArrayList;

public class Professor {
    private String nome;
    private ArrayList<Disciplina> disciplinas;

    public Professor(String nome) {
        this.nome = nome;
        this.disciplinas = new ArrayList<Disciplina>();
    }

    public String getNome() {
        return nome;
    }

    public void adicionarDisciplina(Disciplina disciplina) {
        if (disciplina != null && !disciplinas.contains(disciplina)) {
            disciplinas.add(disciplina);
        }
    }

    public void listarDisciplinas() {
        System.out.println("Professor: " + nome);
        if (disciplinas.isEmpty()) {
            System.out.println("Nenhuma disciplina ministrada.");
            return;
        }
        for (int i = 0; i < disciplinas.size(); i++) {
            System.out.println("- " + disciplinas.get(i).getNome());
        }
    }
}