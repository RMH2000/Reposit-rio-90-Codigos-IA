package TrabalhoFinalDOO.Atividade28Interfaces.Gemini;

public class Televisao implements Controlavel {
    private String marca;
    private boolean ligada;
    private int canalAtual;
    private int volume;

    public Televisao(String marca) {
        this.marca = marca;
        this.ligada = false;
        this.canalAtual = 1;
        this.volume = 15;
    }

    @Override
    public void ligar() {
        if (!this.ligada) {
            this.ligada = true;
            System.out.println("Televisão " + this.marca + " ligada. Canal: " + this.canalAtual + " | Volume: " + this.volume);
        } else {
            System.out.println("Televisão " + this.marca + " já está ligada.");
        }
    }

    @Override
    public void desligar() {
        if (this.ligada) {
            this.ligada = false;
            System.out.println("Televisão " + this.marca + " desligada.");
        } else {
            System.out.println("Televisão " + this.marca + " já está desligada.");
        }
    }

    public void mudarCanal(int novoCanal) {
        if (this.ligada && novoCanal > 0) {
            this.canalAtual = novoCanal;
            System.out.println("Televisão " + this.marca + " mudou para o canal " + this.canalAtual + ".");
        } else {
            System.out.println("Não foi possível mudar de canal. Verifique se a TV está ligada ou se o canal é válido.");
        }
    }

    public void ajustarVolume(int novoVolume) {
        if (this.ligada && novoVolume >= 0 && novoVolume <= 100) {
            this.volume = novoVolume;
            System.out.println("Volume da Televisão " + this.marca + " ajustado para " + this.volume + ".");
        }
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public boolean isLigada() {
        return ligada;
    }

    public int getCanalAtual() {
        return canalAtual;
    }

    public int getVolume() {
        return volume;
    }
}