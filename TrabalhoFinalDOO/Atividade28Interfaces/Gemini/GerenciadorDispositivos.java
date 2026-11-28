package TrabalhoFinalDOO.Atividade28Interfaces.Gemini;

import java.util.ArrayList;

public class GerenciadorDispositivos {
    private ArrayList<Controlavel> dispositivos;

    public GerenciadorDispositivos() {
        this.dispositivos = new ArrayList<>();
    }

    public void adicionarDispositivo(Controlavel dispositivo) {
        if (dispositivo != null) {
            this.dispositivos.add(dispositivo);
        }
    }

    public void ligarTodos() {
        System.out.println("=== Ligando todos os dispositivos ===");
        for (Controlavel dispositivo : this.dispositivos) {
            dispositivo.ligar();
        }
        System.out.println("--------------------------------------------------");
    }

    public void desligarTodos() {
        System.out.println("=== Desligando todos os dispositivos ===");
        for (Controlavel dispositivo : this.dispositivos) {
            dispositivo.desligar();
        }
        System.out.println("--------------------------------------------------");
    }

    public ArrayList<Controlavel> getDispositivos() {
        return dispositivos;
    }
}