package TrabalhoFinalDOO.Atividade26SobrecargaDeMétodos.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        ConversorUnidades conversor = new ConversorUnidades();

        System.out.println("=== Sobrecarga de métodos ===");
        System.out.println("Cada chamada de converter(...) escolhe a versão do método");
        System.out.println("conforme o tipo e a quantidade de parâmetros informados.");
        System.out.println();

        // Parâmetro do tipo int -> metros para centímetros
        int metros = 10;
        double resultado1 = conversor.converter(metros);
        System.out.println(metros + " metros = " + resultado1 + " centímetros");

        // Parâmetro do tipo double -> quilômetros para metros
        double quilometros = 2.5;
        double resultado2 = conversor.converter(quilometros);
        System.out.println(quilometros + " quilômetros = " + resultado2 + " metros");

        // Parâmetro do tipo float -> quilogramas para gramas
        float quilogramas = 3.75f;
        float resultado3 = conversor.converter(quilogramas);
        System.out.println(quilogramas + " quilogramas = " + resultado3 + " gramas");

        // Parâmetro do tipo long -> horas para minutos
        long horas = 5L;
        long resultado4 = conversor.converter(horas);
        System.out.println(horas + " horas = " + resultado4 + " minutos");

        System.out.println();

        System.out.println("=== Outras conversões com tipos diferentes ===");

        int metros2 = 50;
        System.out.println(metros2 + " metros = " + conversor.converter(metros2) + " centímetros");

        double quilometros2 = 7.25;
        System.out.println(quilometros2 + " quilômetros = " + conversor.converter(quilometros2) + " metros");

        float quilogramas2 = 1.5f;
        System.out.println(quilogramas2 + " quilogramas = " + conversor.converter(quilogramas2) + " gramas");

        long horas2 = 12L;
        System.out.println(horas2 + " horas = " + conversor.converter(horas2) + " minutos");

        System.out.println();

        System.out.println("=== Mais exemplos de conversões ===");

        int metros3 = 3;
        System.out.println(metros3 + " metros = " + conversor.converter(metros3) + " centímetros");

        double quilometros3 = 0.5;
        System.out.println(quilometros3 + " quilômetros = " + conversor.converter(quilometros3) + " metros");

        float quilogramas3 = 10.0f;
        System.out.println(quilogramas3 + " quilogramas = " + conversor.converter(quilogramas3) + " gramas");

        long horas3 = 24L;
        System.out.println(horas3 + " horas = " + conversor.converter(horas3) + " minutos");
    }
}