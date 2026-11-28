package TrabalhoFinalDOO.Atividade28Interfaces.Gemini;

public class Ventilador implements Controlavel {
    private String marca;
    private boolean ligado;
    private int velocidade;

    public Ventilador(String marca) {
        this.marca = marca;
        this.ligado = false;
        this.velocidade = 0;
    }

    @Override
    public void ligar() {
        if (!this.ligado) {
            this.ligado = true;
            this.velocidade = 1;
            System.out.println("Ventilador " + this.marca + " ligado na velocidade " + this.velocidade + ".");
        } else {
            System.out.println("Ventilador " + this.marca + " já está ligado.");
        }
    }

    @Override
    public void desligar() {
        if (this.ligado) {
            this.ligado = false;
            this.velocidade = 0;
            System.out.println("Ventilador " + this.marca + " desligado.");
        } else {
            System.out.println("Ventilador " + this.marca + " já está desligado.");
        }
    }

    public void alterarVelocidade(int novaVelocidade) {
        if (this.ligado && novaVelocidade >= 1 && novaVelocidade <= 3) {
            this.velocidade = novaVelocidade;
            System.out.println("Velocidade do Ventilador " + this.marca + " alterada para " + this.velocidade + ".");
        } else {
            System.out.println("Não foi possível alterar a velocidade. Ligue o ventilador ou informe uma velocidade entre 1 e 3.");
        }
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public boolean isLigado() {
        return ligado;
    }

    public int getVelocidade() {
        return velocidade;
    }
}