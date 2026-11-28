package TrabalhoFinalDOO.Atividade29DesenvolvimentoDeAlgoritmos.Gemini;

public class Competidor {
    private String nome;
    private int numeroIdentificacao;
    private double pontuacao;

    public Competidor(String nome, int numeroIdentificacao, double pontuacao) {
        this.nome = nome;
        this.numeroIdentificacao = numeroIdentificacao;
        this.pontuacao = pontuacao;
    }

    public void exibirInformacoes() {
        System.out.printf("ID: %d | Competidor: %s | Pontuação: %.2f%n",
                this.numeroIdentificacao, this.nome, this.pontuacao);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNumeroIdentificacao() {
        return numeroIdentificacao;
    }

    public void setNumeroIdentificacao(int numeroIdentificacao) {
        this.numeroIdentificacao = numeroIdentificacao;
    }

    public double getPontuacao() {
        return pontuacao;
    }

    public void setPontuacao(double pontuacao) {
        this.pontuacao = pontuacao;
    }
}