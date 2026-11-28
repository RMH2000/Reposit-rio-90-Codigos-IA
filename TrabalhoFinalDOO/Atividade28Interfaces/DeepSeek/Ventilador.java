package TrabalhoFinalDOO.Atividade28Interfaces.DeepSeek;

// Arquivo: Ventilador.java

public class Ventilador implements Controlavel {
    private String marca;
    private boolean ligado;
    private int velocidade;

    public Ventilador(String marca) {
        this.marca = marca;
        this.ligado = false;
        this.velocidade = 1;
    }

    public String getMarca() {
        return marca;
    }

    public boolean estaLigado() {
        return ligado;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public void alterarVelocidade(int novaVelocidade) {
        if (!ligado) {
            System.out.println("O ventilador está desligado. Ligue-o antes de alterar a velocidade.");
            return;
        }

        if (novaVelocidade < 1 || novaVelocidade > 3) {
            System.out.println("Velocidade inválida. Escolha entre 1 e 3.");
            return;
        }

        velocidade = novaVelocidade;
        System.out.println("Ventilador " + marca + " na velocidade " + velocidade + ".");
    }

    @Override
    public void ligar() {
        if (ligado) {
            System.out.println("O ventilador " + marca + " já está ligado.");
            return;
        }

        ligado = true;
        System.out.println("Ventilador " + marca + " ligado na velocidade " + velocidade + ".");
    }

    @Override
    public void desligar() {
        if (!ligado) {
            System.out.println("O ventilador " + marca + " já está desligado.");
            return;
        }

        ligado = false;
        System.out.println("Ventilador " + marca + " desligado.");
    }

    public void exibirInformacoes() {
        System.out.println("Dispositivo: Ventilador");
        System.out.println("Marca: " + marca);
        System.out.println("Estado: " + (ligado ? "Ligado" : "Desligado"));
        System.out.println("Velocidade: " + velocidade);
        System.out.println();
    }
}