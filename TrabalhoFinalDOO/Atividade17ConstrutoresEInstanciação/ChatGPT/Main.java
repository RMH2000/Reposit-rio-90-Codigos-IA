package TrabalhoFinalDOO.Atividade17ConstrutoresEInstanciação.ChatGPT;

public class Main {
    public static void main(String[] args) {

        Quarto quarto1 = new Quarto(101, "Simples", 150.00);
        Quarto quarto2 = new Quarto(102, "Duplo", 250.00);
        Quarto quarto3 = new Quarto(201, "Luxo", 400.00);
        Quarto quarto4 = new Quarto(202, "Suíte", 600.00);

        System.out.println("=== QUARTOS DISPONÍVEIS ===");

        quarto1.exibirInformacoes();
        quarto2.exibirInformacoes();
        quarto3.exibirInformacoes();
        quarto4.exibirInformacoes();

        System.out.println("=== RESERVANDO QUARTOS ===");

        quarto1.reservar();
        quarto3.reservar();

        System.out.println("\n=== TENTANDO RESERVAR QUARTO OCUPADO ===");

        quarto1.reservar();

        System.out.println("\n=== CALCULANDO ESTADIAS ===");

        System.out.println("Quarto 101 - 5 diárias: R$ "
                + quarto1.calcularEstadia(5));

        System.out.println("Quarto 102 - 3 diárias: R$ "
                + quarto2.calcularEstadia(3));

        System.out.println("Quarto 201 - 7 diárias: R$ "
                + quarto3.calcularEstadia(7));

        System.out.println("\n=== LIBERANDO QUARTOS ===");

        quarto1.liberar();
        quarto3.liberar();

        System.out.println("\n=== ESTADO FINAL DOS QUARTOS ===");

        quarto1.exibirInformacoes();
        quarto2.exibirInformacoes();
        quarto3.exibirInformacoes();
        quarto4.exibirInformacoes();
    }
}