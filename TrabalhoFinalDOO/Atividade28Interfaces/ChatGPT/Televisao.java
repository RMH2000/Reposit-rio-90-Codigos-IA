package TrabalhoFinalDOO.Atividade28Interfaces.ChatGPT;

public class Televisao implements Controlavel {
    private String marca;
    private int canal;
    private boolean ligada;

    public Televisao(String marca, int canal) {
        this.marca = marca;
        this.canal = canal;
        this.ligada = false;
    }

    @Override
    public void ligar() {
        ligada = true;
        System.out.println("Televisão " + marca + " ligada no canal " + canal + ".");
    }

    @Override
    public void desligar() {
        ligada = false;
        System.out.println("Televisão " + marca + " desligada.");
    }

    public void mudarCanal(int canal) {
        if (ligada) {
            this.canal = canal;
            System.out.println("Canal alterado para " + canal + ".");
        } else {
            System.out.println("A televisão está desligada.");
        }
    }
}