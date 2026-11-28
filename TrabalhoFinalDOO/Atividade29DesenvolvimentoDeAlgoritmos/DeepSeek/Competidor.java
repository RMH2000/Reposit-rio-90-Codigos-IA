package TrabalhoFinalDOO.Atividade29DesenvolvimentoDeAlgoritmos.DeepSeek;

// Arquivo: Competidor.java

public class Competidor {
    private String nome;
    private int numeroDeIdentificacao;
    private double pontuacao;

    public Competidor(String nome, int numeroDeIdentificacao, double pontuacao) {
        this.nome = nome;
        this.numeroDeIdentificacao = numeroDeIdentificacao;
        this.pontuacao = pontuacao;
    }

    public String getNome() {
        return nome;
    }

    public int getNumeroDeIdentificacao() {
        return numeroDeIdentificacao;
    }

    public double getPontuacao() {
        return pontuacao;
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Número de identificação: " + numeroDeIdentificacao);
        System.out.println("Pontuação: " + String.format("%.2f", pontuacao));
        System.out.println();
    }
}