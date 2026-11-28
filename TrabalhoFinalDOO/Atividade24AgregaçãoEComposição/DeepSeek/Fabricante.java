package TrabalhoFinalDOO.Atividade24AgregaçãoEComposição.DeepSeek;

// Arquivo: Fabricante.java

public class Fabricante {
    private String nome;
    private String paisDeOrigem;

    public Fabricante(String nome, String paisDeOrigem) {
        this.nome = nome;
        this.paisDeOrigem = paisDeOrigem;
    }

    public String getNome() {
        return nome;
    }

    public String getPaisDeOrigem() {
        return paisDeOrigem;
    }

    public void exibirInformacoes() {
        System.out.println("Fabricante: " + nome);
        System.out.println("País de origem: " + paisDeOrigem);
    }
}