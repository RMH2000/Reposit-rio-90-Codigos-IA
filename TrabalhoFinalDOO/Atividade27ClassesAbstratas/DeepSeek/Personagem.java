package TrabalhoFinalDOO.Atividade27ClassesAbstratas.DeepSeek;

// Arquivo: Personagem.java

public abstract class Personagem {
    protected String nome;
    protected int quantidadeDeVida;
    protected int nivel;

    public Personagem(String nome, int quantidadeDeVida, int nivel) {
        this.nome = nome;
        this.quantidadeDeVida = quantidadeDeVida;
        this.nivel = nivel;
    }

    public String getNome() {
        return nome;
    }

    public int getNivel() {
        return nivel;
    }

    public void receberDano(int dano) {
        if (dano <= 0) {
            System.out.println("Dano inválido. O valor deve ser maior que zero.");
            return;
        }

        quantidadeDeVida = quantidadeDeVida - dano;

        if (quantidadeDeVida < 0) {
            quantidadeDeVida = 0;
        }

        System.out.println(nome + " recebeu " + dano + " de dano. Vida atual: "
                + quantidadeDeVida);
    }

    public int consultarQuantidadeDeVida() {
        return quantidadeDeVida;
    }

    public boolean estaVivo() {
        return quantidadeDeVida > 0;
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Quantidade de vida: " + quantidadeDeVida);
        System.out.println("Nível: " + nivel);
    }

    public abstract void atacar();
}