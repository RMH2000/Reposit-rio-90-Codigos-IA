package TrabalhoFinalDOO.Atividade23MultiplicidadeERelacionamentosEntreClasses.Gemini;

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
        if (jogador != null) {
            this.jogadores.add(jogador);
        }
    }

    public void consultarJogadores() {
        System.out.println("=== Elenco da Equipe: " + this.nome + " (" + this.cidade + ") ===");
        if (this.jogadores.isEmpty()) {
            System.out.println("Nenhum jogador cadastrado nesta equipe.");
        } else {
            for (Jogador jogador : this.jogadores) {
                jogador.exibirInformacoes();
            }
        }
        System.out.println("--------------------------------------------------");
    }

    public int consultarQuantidadeJogadores() {
        return this.jogadores.size();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public ArrayList<Jogador> getJogadores() {
        return jogadores;
    }
}