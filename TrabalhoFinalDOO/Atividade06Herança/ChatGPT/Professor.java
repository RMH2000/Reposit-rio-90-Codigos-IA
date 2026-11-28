package TrabalhoFinalDOO.Atividade06Herança.ChatGPT;

import java.util.ArrayList;

public class Professor {
    private String nome;
    private String especialidade;
    private ArrayList<Disciplina> disciplinas;

    public Professor(String nome, String especialidade) {
        this.nome = nome;
        this.especialidade = especialidade;
        this.disciplinas = new ArrayList<>();
    }

    public void adicionarDisciplina(Disciplina disciplina) {
        disciplinas.add(disciplina);
    }

    public void listarDisciplinas() {
        System.out.println("Disciplinas ministradas por " + nome + ":");

        for (Disciplina disciplina : disciplinas) {
            System.out.println(disciplina.getNome());
        }
    }

    public String getNome() {
        return nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }
}