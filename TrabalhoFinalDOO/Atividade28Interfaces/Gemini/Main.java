package TrabalhoFinalDOO.Atividade28Interfaces.Gemini;

public class Main {
    public static void main(String[] args) {
        Televisao tvSala = new Televisao("Samsung Smart 50\"");
        Computador pcEstudo = new Computador("Dell Inspiron", "Linux Ubuntu");
        Ventilador ventiladorQuarto = new Ventilador("Arno Turbo");

        GerenciadorDispositivos gerenciador = new GerenciadorDispositivos();
        gerenciador.adicionarDispositivo(tvSala);
        gerenciador.adicionarDispositivo(pcEstudo);
        gerenciador.adicionarDispositivo(ventiladorQuarto);

        gerenciador.ligarTodos();

        System.out.println("=== Operações Individuais ===");
        tvSala.mudarCanal(12);
        tvSala.ajustarVolume(30);

        pcEstudo.executarPrograma("IntelliJ IDEA");

        ventiladorQuarto.alterarVelocidade(3);
        System.out.println("--------------------------------------------------");

        gerenciador.desligarTodos();

        System.out.println("=== Tentativa de Uso com Dispositivos Desligados ===");
        pcEstudo.executarPrograma("Navegador Web");
        tvSala.mudarCanal(5);
    }
}