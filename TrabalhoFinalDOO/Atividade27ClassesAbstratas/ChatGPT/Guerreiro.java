package TrabalhoFinalDOO.Atividade27ClassesAbstratas.ChatGPT;

public class Guerreiro extends Personagem {
    private int forca;
    private String arma;

    public Guerreiro(String nome, int vida, int nivel, int forca, String arma) {
        super(nome, vida, nivel);
        this.forca = forca;
        this.arma = arma;
    }

    @Override
    public void atacar() {
        System.out.println(nome + " ataca com " + arma
                + ", causando " + forca + " de dano!");
    }

    @Override
    public void apresentarInformacoes() {
        super.apresentarInformacoes();
        System.out.println("Força: " + forca);
        System.out.println("Arma: " + arma);
    }
}