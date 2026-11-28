package TrabalhoFinalDOO.Atividade26SobrecargaDeMétodos.ChatGPT;

public class Main {
    public static void main(String[] args) {
        ConversorUnidades conversor = new ConversorUnidades();

        double metros = 5.5;
        int quilometros = 3;
        long quilogramas = 2;
        float horas = 1.5f;

        System.out.println("=== CONVERSÃO DE UNIDADES ===");

        System.out.println(metros + " metros = "
                + conversor.converter(metros) + " centímetros");

        System.out.println(quilometros + " quilômetros = "
                + conversor.converter(quilometros) + " metros");

        System.out.println(quilogramas + " quilogramas = "
                + conversor.converter(quilogramas) + " gramas");

        System.out.println(horas + " horas = "
                + conversor.converter(horas) + " minutos");
    }
}