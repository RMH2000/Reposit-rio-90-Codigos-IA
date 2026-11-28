package TrabalhoFinalDOO.Atividade27ClassesAbstratas.DeepSeek;

// Arquivo: Guerreiro.java

public class Guerreiro extends Personagem {
    private String tipoDeArma;
    private int forcaFisica;

    public Guerreiro(String nome, int quantidadeDeVida, int nivel,
                     String tipoDeArma, int forcaFisica) {
        super(nome, quantidadeDeVida, nivel);
        this.tipoDeArma = tipoDeArma;
        this.forcaFisica = forcaFisica;
    }

    public String getTipoDeArma() {
        return tipoDeArma;
    }

    public int getForcaFisica() {
        return forcaFisica;
    }

    @Override
    public void atacar() {
        if (!estaVivo()) {
            System.out.println(nome + " não pode atacar, pois está sem vida.");
            return;
        }

        int danoDoAtaque = forcaFisica + (nivel * 2);
        System.out.println(nome + " atacou com " + tipoDeArma
                + " causando " + danoDoAtaque + " de dano físico!");
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Classe: Guerreiro");
        System.out.println("Tipo de arma: " + tipoDeArma);
        System.out.println("Força física: " + forcaFisica);
        System.out.println();
    }
}
