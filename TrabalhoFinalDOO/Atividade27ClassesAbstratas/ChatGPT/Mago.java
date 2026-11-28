package TrabalhoFinalDOO.Atividade27ClassesAbstratas.ChatGPT;

public class Mago extends Personagem {
    private int poderMagico;
    private String magia;

    public Mago(String nome, int vida, int nivel, int poderMagico, String magia) {
        super(nome, vida, nivel);
        this.poderMagico = poderMagico;
        this.magia = magia;
    }

    @Override
    public void atacar() {
        System.out.println(nome + " utiliza " + magia
                + ", causando " + poderMagico + " de dano mágico!");
    }

    @Override
    public void apresentarInformacoes() {
        super.apresentarInformacoes();
        System.out.println("Poder mágico: " + poderMagico);
        System.out.println("Magia: " + magia);
    }
}