package TrabalhoFinalDOO.Atividade21Herança.ChatGPT;

public class Leao extends Animal {
    private double tamanhoJuba;

    public Leao(String nome, int idade, double tamanhoJuba) {
        super(nome, idade, "Leão");
        this.tamanhoJuba = tamanhoJuba;
    }

    @Override
    public void apresentarInformacoes() {
        super.apresentarInformacoes();
        System.out.println("Tamanho da juba: " + tamanhoJuba + " cm");
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " está rugindo: ROAAAAR!");
    }

    public void cacar() {
        System.out.println(nome + " está caçando.");
    }
}