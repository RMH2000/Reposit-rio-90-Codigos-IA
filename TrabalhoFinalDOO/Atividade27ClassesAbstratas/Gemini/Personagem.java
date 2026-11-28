package TrabalhoFinalDOO.Atividade27ClassesAbstratas.Gemini;

public abstract class Personagem {
    protected String nome;
    protected int quantidadeVida;
    protected int nivel;

    public Personagem(String nome, int quantidadeVida, int nivel) {
        this.nome = nome;
        this.quantidadeVida = quantidadeVida;
        this.nivel = nivel;
    }

    public abstract void atacar(Personagem alvo);

    public void receberDano(int dano) {
        if (dano > 0) {
            this.quantidadeVida -= dano;
            if (this.quantidadeVida < 0) {
                this.quantidadeVida = 0;
            }
        }
    }

    public int consultarQuantidadeVida() {
        return this.quantidadeVida;
    }

    public void exibirStatus() {
        System.out.println("Personagem: " + this.nome + " | Nível: " + this.nivel + " | Vida: " + this.quantidadeVida);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }
}