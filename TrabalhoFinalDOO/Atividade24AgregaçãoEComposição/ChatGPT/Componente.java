package TrabalhoFinalDOO.Atividade24AgregaçãoEComposição.ChatGPT;

public class Componente {
    private String nome;
    private String modelo;
    private double preco;
    private Fabricante fabricante;

    public Componente(String nome, String modelo, double preco, Fabricante fabricante) {
        this.nome = nome;
        this.modelo = modelo;
        this.preco = preco;
        this.fabricante = fabricante;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public void apresentarInformacoes() {
        System.out.println("Componente: " + nome);
        System.out.println("Modelo: " + modelo);
        System.out.printf("Preço: R$ %.2f%n", preco);
        System.out.println("Fabricante: " + fabricante.getNome());
        System.out.println("País de origem: " + fabricante.getPaisOrigem());
    }
}