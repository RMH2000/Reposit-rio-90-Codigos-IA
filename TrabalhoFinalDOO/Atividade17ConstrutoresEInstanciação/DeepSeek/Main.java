package TrabalhoFinalDOO.Atividade17ConstrutoresEInstanciação.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        Quarto quarto1 = new Quarto(101, "Solteiro", 150.00);
        Quarto quarto2 = new Quarto(202, "Casal", 250.00);
        Quarto quarto3 = new Quarto(303, "Luxo", 400.00);

        System.out.println("=== Informações iniciais dos quartos ===");
        quarto1.exibirInformacoes();
        quarto2.exibirInformacoes();
        quarto3.exibirInformacoes();

        System.out.println("=== Reservando os quartos 1 e 3 ===");
        quarto1.reservar();
        quarto3.reservar();
        System.out.println();

        System.out.println("=== Tentando reservar novamente o quarto 1 ===");
        quarto1.reservar();
        System.out.println();

        System.out.println("=== Calculando preço de estadia ===");
        System.out.println("Quarto 1 por 3 diárias: R$ " + quarto1.calcularPrecoDaEstadia(3));
        System.out.println("Quarto 2 por 5 diárias: R$ " + quarto2.calcularPrecoDaEstadia(5));
        System.out.println("Quarto 3 por 2 diárias: R$ " + quarto3.calcularPrecoDaEstadia(2));
        System.out.println();

        System.out.println("=== Liberando o quarto 3 ===");
        quarto3.liberar();
        System.out.println();

        System.out.println("=== Tentando liberar o quarto 2 ===");
        quarto2.liberar();
        System.out.println();

        System.out.println("=== Informações finais dos quartos ===");
        quarto1.exibirInformacoes();
        quarto2.exibirInformacoes();
        quarto3.exibirInformacoes();
    }
}