package TrabalhoFinalDOO.Atividade28Interfaces.DeepSeek;

// Arquivo: Computador.java

public class Computador implements Controlavel {
    private String modelo;
    private String sistemaOperacional;
    private boolean ligado;
    private int memoriaRamEmGb;

    public Computador(String modelo, String sistemaOperacional, int memoriaRamEmGb) {
        this.modelo = modelo;
        this.sistemaOperacional = sistemaOperacional;
        this.memoriaRamEmGb = memoriaRamEmGb;
        this.ligado = false;
    }

    public String getModelo() {
        return modelo;
    }

    public String getSistemaOperacional() {
        return sistemaOperacional;
    }

    public int getMemoriaRamEmGb() {
        return memoriaRamEmGb;
    }

    public boolean estaLigado() {
        return ligado;
    }

    public void executarPrograma(String nomeDoPrograma) {
        if (!ligado) {
            System.out.println("O computador está desligado. Ligue-o antes de executar programas.");
            return;
        }

        System.out.println("Computador " + modelo + " executando o programa: " + nomeDoPrograma);
    }

    @Override
    public void ligar() {
        if (ligado) {
            System.out.println("O computador " + modelo + " já está ligado.");
            return;
        }

        ligado = true;
        System.out.println("Computador " + modelo + " ligado. Sistema operacional: "
                + sistemaOperacional + ".");
    }

    @Override
    public void desligar() {
        if (!ligado) {
            System.out.println("O computador " + modelo + " já está desligado.");
            return;
        }

        ligado = false;
        System.out.println("Computador " + modelo + " desligado.");
    }

    public void exibirInformacoes() {
        System.out.println("Dispositivo: Computador");
        System.out.println("Modelo: " + modelo);
        System.out.println("Sistema operacional: " + sistemaOperacional);
        System.out.println("Memória RAM: " + memoriaRamEmGb + " GB");
        System.out.println("Estado: " + (ligado ? "Ligado" : "Desligado"));
        System.out.println();
    }
}