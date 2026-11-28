package TrabalhoFinalDOO.Atividade28Interfaces.DeepSeek;

// Arquivo: Televisao.java

public class Televisao implements Controlavel {
    private String marca;
    private int polegadas;
    private boolean ligada;
    private int canalAtual;

    public Televisao(String marca, int polegadas) {
        this.marca = marca;
        this.polegadas = polegadas;
        this.ligada = false;
        this.canalAtual = 1;
    }

    public String getMarca() {
        return marca;
    }

    public int getPolegadas() {
        return polegadas;
    }

    public boolean estaLigada() {
        return ligada;
    }

    public int getCanalAtual() {
        return canalAtual;
    }

    public void trocarCanal(int novoCanal) {
        if (!ligada) {
            System.out.println("A televisão está desligada. Ligue-a antes de trocar de canal.");
            return;
        }

        if (novoCanal <= 0) {
            System.out.println("Canal inválido.");
            return;
        }

        canalAtual = novoCanal;
        System.out.println("Televisão " + marca + " mudou para o canal " + canalAtual + ".");
    }

    @Override
    public void ligar() {
        if (ligada) {
            System.out.println("A televisão " + marca + " já está ligada.");
            return;
        }

        ligada = true;
        System.out.println("Televisão " + marca + " ligada. Exibindo o canal " + canalAtual + ".");
    }

    @Override
    public void desligar() {
        if (!ligada) {
            System.out.println("A televisão " + marca + " já está desligada.");
            return;
        }

        ligada = false;
        System.out.println("Televisão " + marca + " desligada.");
    }

    public void exibirInformacoes() {
        System.out.println("Dispositivo: Televisão");
        System.out.println("Marca: " + marca);
        System.out.println("Polegadas: " + polegadas);
        System.out.println("Estado: " + (ligada ? "Ligada" : "Desligada"));
        System.out.println("Canal atual: " + canalAtual);
        System.out.println();
    }
}