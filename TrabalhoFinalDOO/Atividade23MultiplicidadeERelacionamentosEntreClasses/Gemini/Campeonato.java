package TrabalhoFinalDOO.Atividade23MultiplicidadeERelacionamentosEntreClasses.Gemini;

import java.util.ArrayList;

public class Campeonato {
    private String nome;
    private ArrayList<Equipe> equipes;

    public Campeonato(String nome) {
        this.nome = nome;
        this.equipes = new ArrayList<>();
    }

    public void cadastrarEquipe(Equipe equipe) {
        if (equipe != null) {
            this.equipes.add(equipe);
        }
    }

    public void listarEquipesParticipantes() {
        System.out.println("=== Equipes Participantes - " + this.nome + " ===");
        if (this.equipes.isEmpty()) {
            System.out.println("Nenhuma equipe cadastrada no campeonato.");
        } else {
            for (Equipe equipe : this.equipes) {
                System.out.println("- " + equipe.getNome() + " | Cidade: " + equipe.getCidade());
            }
        }
        System.out.println("--------------------------------------------------");
    }

    public void consultarQuantidadeJogadoresPorEquipe() {
        System.out.println("=== Quantidade de Jogadores por Equipe ===");
        if (this.equipes.isEmpty()) {
            System.out.println("Nenhuma equipe cadastrada.");
        } else {
            for (Equipe equipe : this.equipes) {
                System.out.println(equipe.getNome() + ": " + equipe.consultarQuantidadeJogadores() + " jogador(es)");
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

    public ArrayList<Equipe> getEquipes() {
        return equipes;
    }
}