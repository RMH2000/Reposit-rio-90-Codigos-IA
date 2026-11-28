package TrabalhoFinalDOO.Atividade17ConstrutoresEInstanciação.Gemini;

public class Main {
    public static void main(String[] args) {
        Quarto quarto1 = new Quarto(101, "Solteiro", 150.00);
        Quarto quarto2 = new Quarto(205, "Casal", 260.00);
        Quarto quarto3 = new Quarto(310, "Suíte Luxo", 480.00);

        System.out.println("=== Estado Inicial dos Quartos ===");
        quarto1.exibirInformacoes();
        quarto2.exibirInformacoes();
        quarto3.exibirInformacoes();

        System.out.println("Reservando quarto " + quarto1.getNumero() + ": " + (quarto1.reservar() ? "Reservado com sucesso" : "Quarto já ocupado"));
        System.out.println("Tentando reservar quarto " + quarto1.getNumero() + " novamente: " + (quarto1.reservar() ? "Reservado com sucesso" : "Quarto já ocupado"));
        System.out.println("Reservando quarto " + quarto3.getNumero() + ": " + (quarto3.reservar() ? "Reservado com sucesso" : "Quarto já ocupado"));
        System.out.println("--------------------------------");

        int diarias = 4;
        System.out.printf("Valor para %d diárias no quarto %d (%s): R$ %.2f%n",
                diarias, quarto1.getNumero(), quarto1.getTipo(), quarto1.calcularPrecoEstadia(diarias));
        System.out.printf("Valor para %d diárias no quarto %d (%s): R$ %.2f%n",
                diarias, quarto3.getNumero(), quarto3.getTipo(), quarto3.calcularPrecoEstadia(diarias));
        System.out.println("--------------------------------");

        quarto1.liberar();
        System.out.println("Após liberar o quarto " + quarto1.getNumero() + ":");
        quarto1.exibirInformacoes();
        quarto3.exibirInformacoes();
    }
}