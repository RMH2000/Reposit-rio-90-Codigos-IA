package TrabalhoFinalDOO.Atividade21Herança.DeepSeek;

// Arquivo: Leao.java

public class Leao extends Animal {
    private String corDaJuba;

    public Leao(String nome, int idade, String corDaJuba) {
        super(nome, idade, "Leão");
        this.corDaJuba = corDaJuba;
    }

    public String getCorDaJuba() {
        return corDaJuba;
    }

    @Override
    public void apresentarInformacoes() {
        super.apresentarInformacoes();
        System.out.println("Cor da juba: " + corDaJuba);
        System.out.println();
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + " ruge: ROOOAAAR!");
    }

    public void descansar() {
        System.out.println(nome + " está descansando à sombra, como o rei da selva.");
    }
}