package TrabalhoFinalDOO.Atividade24AgregaçãoEComposição.DeepSeek;

// Arquivo: Componente.java

public class Componente {
    private String nome;
    private String modelo;
    private double preco;
    private Fabricante fabricante;

    // Agregação: o Fabricante é recebido por referência e pode existir
    // de forma independente do Componente.
    public Componente(String nome, String modelo, double preco, Fabricante fabricante) {
        this.nome = nome;
        this.modelo = modelo;
        this.preco = preco;
        this.fabricante = fabricante;
    }

    public String getNome() {
        return nome;
    }

    public String getModelo() {
        return modelo;
    }

    public double getPreco() {
        return preco;
    }

    public Fabricante getFabricante() {
        return fabricante;
    }

    public void exibirInformacoes() {
        System.out.println("Componente: " + nome);
        System.out.println("Modelo: " + modelo);
        System.out.println("Preço: R$ " + String.format("%.2f", preco));
        System.out.println("Fabricante: " + fabricante.getNome()
                + " (" + fabricante.getPaisDeOrigem() + ")");
        System.out.println();
    }
}