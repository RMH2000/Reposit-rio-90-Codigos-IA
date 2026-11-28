package TrabalhoFinalDOO.Atividade28Interfaces.ChatGPT;

public class Computador implements Controlavel {
    private String processador;
    private int memoriaRAM;
    private boolean ligado;

    public Computador(String processador, int memoriaRAM) {
        this.processador = processador;
        this.memoriaRAM = memoriaRAM;
        this.ligado = false;
    }

    @Override
    public void ligar() {
        ligado = true;
        System.out.println("Computador com processador " + processador + " ligado.");
    }

    @Override
    public void desligar() {
        ligado = false;
        System.out.println("Computador desligado.");
    }

    public void apresentarInformacoes() {
        System.out.println("Processador: " + processador);
        System.out.println("Memória RAM: " + memoriaRAM + " GB");
        System.out.println("Estado: " + (ligado ? "Ligado" : "Desligado"));
    }
}