package TrabalhoFinalDOO.Atividade23MultiplicidadeERelacionamentosEntreClasses.DeepSeek;

// Arquivo: Equipe.java

import java.util.ArrayList;

public class Equipe {
    private String nome;
    private String cidade;
    private ArrayList<Jogador> jogadores;

    public Equipe(String nome, String cidade) {
        this.nome = nome;
        this.cidade = cidade;
        this.jogadores = new ArrayList<Jogador>();
    }

    public String getNome() {
        return nome;
    }

    public String getCidade() {
        return cidade;
    }

    public ArrayList<Jogador> getJogadores() {
        return jogadores;
    }

    public void adicionarJogador(Jogador jogador) {
        if (jogador == null) {
            System.out.println("Jogador inválido.");
            return;
        }

        jogadores.add(jogador);
        System.out.println("Jogador \"" + jogador.getNome() + "\" adicionado à equipe "
                + nome + ".");
    }

    public int quantidadeDeJogadores() {
        return jogadores.size();
    }

    public void consultarJogadores() {
        System.out.println("Jogadores da equipe " + nome + " (" + cidade + "):");

        if (jogadores.isEmpty()) {
            System.out.println("Nenhum jogador cadastrado.");
            System.out.println();
            return;
        }

        for (int i = 0; i < jogadores.size(); i++) {
            System.out.println("Jogador " + (i + 1) + ":");
            jogadores.get(i).exibirInformacoes();
        }
    }

    public void exibirInformacoes() {
        System.out.println("Equipe: " + nome);
        System.out.println("Cidade: " + cidade);
        System.out.println("Quantidade de jogadores: " + quantidadeDeJogadores());
        System.out.println();
    }
}