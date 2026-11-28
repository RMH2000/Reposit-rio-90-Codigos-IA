package TrabalhoFinalDOO.Atividade23MultiplicidadeERelacionamentosEntreClasses.ChatGPT;

import java.util.ArrayList;

public class Equipe {
    private String nome;
    private String cidade;
    private ArrayList<Jogador> jogadores;

    public Equipe(String nome, String cidade) {
        this.nome = nome;
        this.cidade = cidade;
        this.jogadores = new ArrayList<>();
    }

    public void adicionarJogador(Jogador jogador) {
        jogadores.add(jogador);
        System.out.println("Jogador adicionado à equipe " + nome + ".");
    }

    public void consultarJogadores() {
        System.out.println("\nJogadores da equipe " + nome + ":");

        if (jogadores.isEmpty()) {
            System.out.println("Nenhum jogador cadastrado.");
            return;
        }

        for (Jogador jogador : jogadores) {
            jogador.apresentarInformacoes();
            System.out.println("--------------------");
        }
    }

    public int consultarQuantidadeJogadores() {
        return jogadores.size();
    }

    public String getNome() {
        return nome;
    }

    public String getCidade() {
        return cidade;
    }
}