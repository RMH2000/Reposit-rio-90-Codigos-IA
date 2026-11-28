package TrabalhoFinalDOO.Atividade27ClassesAbstratas.ChatGPT;

public abstract class Personagem {
    protected String nome;
    protected int vida;
    protected int nivel;

    public Personagem(String nome, int vida, int nivel) {
        this.nome = nome;
        this.vida = vida;
        this.nivel = nivel;
    }

    public void receberDano(int dano) {
        if (dano > 0) {
            vida -= dano;

            if (vida < 0) {
                vida = 0;
            }

            System.out.println(nome + " recebeu " + dano + " de dano.");
        }
    }

    public int consultarVida() {
        return vida;
    }

    public abstract void atacar();

    public void apresentarInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Nível: " + nivel);
        System.out.println("Vida: " + vida);
    }
}