package TrabalhoFinalDOO.Atividade24AgregaçãoEComposição.Gemini;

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

    public void exibirInformacoes() {
        String infoFabricante = (this.fabricante != null)
                ? this.fabricante.getNome() + " (" + this.fabricante.getPaisOrigem() + ")"
                : "Não informado";
        System.out.printf("- %s | Modelo: %s | Fabricante: %s | Preço: R$ %.2f%n",
                this.nome, this.modelo, infoFabricante, this.preco);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public Fabricante getFabricante() {
        return fabricante;
    }

    public void setFabricante(Fabricante fabricante) {
        this.fabricante = fabricante;
    }
}