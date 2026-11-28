package TrabalhoFinalDOO.Atividade23MultiplicidadeERelacionamentosEntreClasses.ChatGPT;

import java.util.ArrayList;

public class Campeonato {
    private String nome;
    private ArrayList<Equipe> equipes;

    public Campeonato(String nome) {
        this.nome = nome;
        this.equipes = new ArrayList<>();
    }

    public void cadastrarEquipe(Equipe equipe) {
        equipes.add(equipe);
        System.out.println("Equipe " + equipe.getNome() + " cadastrada no campeonato.");
    }

    public void listarEquipes() {
        System.out.println("\n=== EQUIPES PARTICIPANTES ===");

        if (equipes.isEmpty()) {
            System.out.println("Nenhuma equipe cadastrada.");
            return;
        }

        for (Equipe equipe : equipes) {
            System.out.println("Equipe: " + equipe.getNome());
            System.out.println("Cidade: " + equipe.getCidade());
            System.out.println("Quantidade de jogadores: "
                    + equipe.consultarQuantidadeJogadores());
            System.out.println("--------------------");
        }
    }

    public void consultarJogadoresEquipe(String nomeEquipe) {
        for (Equipe equipe : equipes) {
            if (equipe.getNome().equalsIgnoreCase(nomeEquipe)) {
                equipe.consultarJogadores();
                return;
            }
        }

        System.out.println("Equipe não encontrada.");
    }

    public void consultarQuantidadeJogadoresEquipes() {
        System.out.println("\n=== QUANTIDADE DE JOGADORES POR EQUIPE ===");

        for (Equipe equipe : equipes) {
            System.out.println(equipe.getNome() + ": "
                    + equipe.consultarQuantidadeJogadores() + " jogadores");
        }
    }
}