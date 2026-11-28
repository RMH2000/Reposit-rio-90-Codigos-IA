package TrabalhoFinalDOO.Atividade21Herança.ChatGPT;

public class Elefante extends Animal {
    private double tamanhoTromba;

    public Elefante(String nome, int idade, double tamanhoTromba) {
        super(nome, idade, "Elefante");
        this.tamanhoTromba = tamanhoTromba;
    }

    @Override
    public void apresentarInformacoes() {
        super.apresentarInformacoes();
        System.out.println("Tamanho da tromba: " + tamanhoTromba + " cm");
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " está fazendo barulho: FUUUU!");
    }

    public void jogarAgua() {
        System.out.println(nome + " está jogando água com a tromba.");
    }
}