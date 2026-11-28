package TrabalhoFinalDOO.Atividade23MultiplicidadeERelacionamentosEntreClasses.DeepSeek;

// Arquivo: Campeonato.java

import java.util.ArrayList;

public class Campeonato {
    private String nome;
    private ArrayList<Equipe> equipes;

    public Campeonato(String nome) {
        this.nome = nome;
        this.equipes = new ArrayList<Equipe>();
    }

    public String getNome() {
        return nome;
    }

    public void cadastrarEquipe(Equipe equipe) {
        if (equipe == null) {
            System.out.println("Equipe inválida.");
            return;
        }

        for (int i = 0; i < equipes.size(); i++) {
            if (equipes.get(i).getNome().equals(equipe.getNome())) {
                System.out.println("Já existe uma equipe com o nome \"" + equipe.getNome() + "\".");
                return;
            }
        }

        equipes.add(equipe);
        System.out.println("Equipe \"" + equipe.getNome() + "\" cadastrada no campeonato "
                + nome + ".");
    }

    public Equipe buscarEquipe(String nomeDaEquipe) {
        for (int i = 0; i < equipes.size(); i++) {
            Equipe equipeAtual = equipes.get(i);

            if (equipeAtual.getNome().equals(nomeDaEquipe)) {
                return equipeAtual;
            }
        }

        return null;
    }

    public void listarEquipes() {
        System.out.println("=== Equipes participantes do campeonato " + nome + " ===");

        if (equipes.isEmpty()) {
            System.out.println("Nenhuma equipe cadastrada.");
            System.out.println();
            return;
        }

        for (int i = 0; i < equipes.size(); i++) {
            equipes.get(i).exibirInformacoes();
        }
    }

    public void consultarQuantidadeDeJogadoresPorEquipe() {
        System.out.println("=== Quantidade de jogadores por equipe ===");

        if (equipes.isEmpty()) {
            System.out.println("Nenhuma equipe cadastrada.");
            System.out.println();
            return;
        }

        for (int i = 0; i < equipes.size(); i++) {
            Equipe equipeAtual = equipes.get(i);
            System.out.println(equipeAtual.getNome() + ": "
                    + equipeAtual.quantidadeDeJogadores() + " jogador(es)");
        }

        System.out.println();
    }
}