package TrabalhoFinalDOO.Atividade21Herança.DeepSeek;

// Arquivo: Macaco.java

public class Macaco extends Animal {
    private String tipoDeAlimentacaoFavorita;

    public Macaco(String nome, int idade, String tipoDeAlimentacaoFavorita) {
        super(nome, idade, "Macaco");
        this.tipoDeAlimentacaoFavorita = tipoDeAlimentacaoFavorita;
    }

    public String getTipoDeAlimentacaoFavorita() {
        return tipoDeAlimentacaoFavorita;
    }

    @Override
    public void apresentarInformacoes() {
        super.apresentarInformacoes();
        System.out.println("Alimentação favorita: " + tipoDeAlimentacaoFavorita);
        System.out.println();
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " faz: U-U-U-U Á-Á-Á!");
    }

    public void pularEntreGalhos() {
        System.out.println(nome + " está pulando entre os galhos das árvores.");
    }
}