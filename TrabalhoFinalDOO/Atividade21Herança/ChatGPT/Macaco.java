package TrabalhoFinalDOO.Atividade21Herança.ChatGPT;

public class Macaco extends Animal {
    private String tipoPelagem;

    public Macaco(String nome, int idade, String tipoPelagem) {
        super(nome, idade, "Macaco");
        this.tipoPelagem = tipoPelagem;
    }

    @Override
    public void apresentarInformacoes() {
        super.apresentarInformacoes();
        System.out.println("Tipo de pelagem: " + tipoPelagem);
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " está fazendo: UH UH AH AH!");
    }

    public void subirArvore() {
        System.out.println(nome + " está subindo em uma árvore.");
    }
}