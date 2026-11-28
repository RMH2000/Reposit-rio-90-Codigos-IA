package TrabalhoFinalDOO.Atividade27ClassesAbstratas.Gemini;

public class Mago extends Personagem {
    private int mana;
    private int poderMagico;

    public Mago(String nome, int quantidadeVida, int nivel, int mana, int poderMagico) {
        super(nome, quantidadeVida, nivel);
        this.mana = mana;
        this.poderMagico = poderMagico;
    }

    @Override
    public void atacar(Personagem alvo) {
        int custoMana = 15;
        if (this.mana >= custoMana) {
            this.mana -= custoMana;
            int danoCalculado = this.poderMagico + (this.nivel * 7);
            System.out.println(this.nome + " (Mago) lança uma Bola de Fogo em " + alvo.getNome() + " causando " + danoCalculado + " de dano! (Mana restante: " + this.mana + ")");
            alvo.receberDano(danoCalculado);
        } else {
            int danoFisico = 5;
            System.out.println(this.nome + " (Mago) está sem mana e ataca " + alvo.getNome() + " com seu cajado causando " + danoFisico + " de dano.");
            alvo.receberDano(danoFisico);
        }
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    public int getPoderMagico() {
        return poderMagico;
    }

    public void setPoderMagico(int poderMagico) {
        this.poderMagico = poderMagico;
    }
}