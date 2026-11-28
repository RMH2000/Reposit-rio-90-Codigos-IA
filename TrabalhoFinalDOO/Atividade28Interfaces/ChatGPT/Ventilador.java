package TrabalhoFinalDOO.Atividade28Interfaces.ChatGPT;

public class Ventilador implements Controlavel {
    private String marca;
    private int velocidade;
    private boolean ligado;

    public Ventilador(String marca, int velocidade) {
        this.marca = marca;
        this.velocidade = velocidade;
        this.ligado = false;
    }

    @Override
    public void ligar() {
        ligado = true;
        System.out.println("Ventilador " + marca + " ligado na velocidade " + velocidade + ".");
    }

    @Override
    public void desligar() {
        ligado = false;
        System.out.println("Ventilador " + marca + " desligado.");
    }

    public void alterarVelocidade(int velocidade) {
        if (ligado && velocidade >= 1 && velocidade <= 3) {
            this.velocidade = velocidade;
            System.out.println("Velocidade alterada para " + velocidade + ".");
        } else {
            System.out.println("Não foi possível alterar a velocidade.");
        }
    }
}
