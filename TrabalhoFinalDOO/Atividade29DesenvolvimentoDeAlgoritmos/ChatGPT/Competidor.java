package TrabalhoFinalDOO.Atividade29DesenvolvimentoDeAlgoritmos.ChatGPT;

public class Competidor {
    private String nome;
    private int numeroIdentificacao;
    private double pontuacao;

    public Competidor(String nome, int numeroIdentificacao, double pontuacao) {
        this.nome = nome;
        this.numeroIdentificacao = numeroIdentificacao;
        this.pontuacao = pontuacao;
    }

    public String getNome() {
        return nome;
    }

    public int getNumeroIdentificacao() {
        return numeroIdentificacao;
    }

    public double getPontuacao() {
        return pontuacao;
    }

    public void apresentarInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Identificação: " + numeroIdentificacao);
        System.out.println("Pontuação: " + pontuacao);
    }
}