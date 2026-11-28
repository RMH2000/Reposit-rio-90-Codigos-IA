package TrabalhoFinalDOO.Atividade27ClassesAbstratas.Gemini;

public class Guerreiro extends Personagem {
    private int forca;
    private String arma;

    public Guerreiro(String nome, int quantidadeVida, int nivel, int forca, String arma) {
        super(nome, quantidadeVida, nivel);
        this.forca = forca;
        this.arma = arma;
    }

    @Override
    public void atacar(Personagem alvo) {
        int danoCalculado = this.forca + (this.nivel * 5);
        System.out.println(this.nome + " (Guerreiro) golpeia " + alvo.getNome() + " com " + this.arma + " causando " + danoCalculado + " de dano!");
        alvo.receberDano(danoCalculado);
    }

    public int getForca() {
        return forca;
    }

    public void setForca(int forca) {
        this.forca = forca;
    }

    public String getArma() {
        return arma;
    }

    public void setArma(String arma) {
        this.arma = arma;
    }
}