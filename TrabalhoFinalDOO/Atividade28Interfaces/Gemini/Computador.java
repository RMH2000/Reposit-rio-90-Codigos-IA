package TrabalhoFinalDOO.Atividade28Interfaces.Gemini;

public class Computador implements Controlavel {
    private String modelo;
    private String sistemaOperacional;
    private boolean ligado;

    public Computador(String modelo, String sistemaOperacional) {
        this.modelo = modelo;
        this.sistemaOperacional = sistemaOperacional;
        this.ligado = false;
    }

    @Override
    public void ligar() {
        if (!this.ligado) {
            this.ligado = true;
            System.out.println("Computador " + this.modelo + " iniciado (" + this.sistemaOperacional + ").");
        } else {
            System.out.println("Computador " + this.modelo + " já está ligado.");
        }
    }

    @Override
    public void desligar() {
        if (this.ligado) {
            this.ligado = false;
            System.out.println("Encerrando " + this.sistemaOperacional + "... Computador " + this.modelo + " desligado.");
        } else {
            System.out.println("Computador " + this.modelo + " já está desligado.");
        }
    }

    public void executarPrograma(String nomePrograma) {
        if (this.ligado) {
            System.out.println("Executando '" + nomePrograma + "' no computador " + this.modelo + ".");
        } else {
            System.out.println("Erro: Ligue o computador " + this.modelo + " antes de executar '" + nomePrograma + "'.");
        }
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getSistemaOperacional() {
        return sistemaOperacional;
    }

    public void setSistemaOperacional(String sistemaOperacional) {
        this.sistemaOperacional = sistemaOperacional;
    }

    public boolean isLigado() {
        return ligado;
    }
}