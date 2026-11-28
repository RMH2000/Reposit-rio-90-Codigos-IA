package TrabalhoFinalDOO.Atividade21Herança.Gemini;

public class Macaco extends Animal {
    private String frutaFavorita;

    public Macaco(String nome, int idade, String frutaFavorita) {
        super(nome, idade, "Sapajus apella (Macaco-prego)");
        this.frutaFavorita = frutaFavorita;
    }

    public void pularEntreGalhos() {
        System.out.println(this.nome + " está pulando agilmente entre os galhos das árvores em busca de " + this.frutaFavorita + ".");
    }

    @Override
    public void emitirSom() {
        System.out.println(this.nome + " guincha: U-U-Á-Á-Á!");
    }

    @Override
    public void apresentarInformacoes() {
        System.out.println("=== Ficha do Macaco ===");
        super.apresentarInformacoes();
        System.out.println("Fruta Favorita: " + this.frutaFavorita);
        System.out.println("--------------------------------");
    }

    public String getFrutaFavorita() {
        return frutaFavorita;
    }

    public void setFrutaFavorita(String frutaFavorita) {
        this.frutaFavorita = frutaFavorita;
    }
}