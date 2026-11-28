package TrabalhoFinalDOO.Atividade27ClassesAbstratas.DeepSeek;

// Arquivo: Mago.java

public class Mago extends Personagem {
    private String elementoMagico;
    private int poderMagico;

    public Mago(String nome, int quantidadeDeVida, int nivel,
                String elementoMagico, int poderMagico) {
        super(nome, quantidadeDeVida, nivel);
        this.elementoMagico = elementoMagico;
        this.poderMagico = poderMagico;
    }

    public String getElementoMagico() {
        return elementoMagico;
    }

    public int getPoderMagico() {
        return poderMagico;
    }

    @Override
    public void atacar() {
        if (!estaVivo()) {
            System.out.println(nome + " não pode atacar, pois está sem vida.");
            return;
        }

        int danoDoAtaque = poderMagico + (nivel * 3);
        System.out.println(nome + " lançou uma magia de " + elementoMagico
                + " causando " + danoDoAtaque + " de dano mágico!");
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Classe: Mago");
        System.out.println("Elemento mágico: " + elementoMagico);
        System.out.println("Poder mágico: " + poderMagico);
        System.out.println();
    }
}