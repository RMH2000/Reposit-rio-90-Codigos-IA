package TrabalhoFinalDOO.Atividade26SobrecargaDeMétodos.Gemini;

public class Main {
    public static void main(String[] args) {
        ConversorUnidades conversor = new ConversorUnidades();

        double metros = 2.5;
        double centimetros = conversor.converter(metros);
        System.out.printf("%.2f metros equivalem a %.2f centímetros%n", metros, centimetros);

        double quilometros = 4.2;
        double metrosConvertidos = conversor.converter(quilometros, true);
        System.out.printf("%.2f quilômetros equivalem a %.2f metros%n", quilometros, metrosConvertidos);

        double quilogramas = 3.75;
        double gramas = conversor.converter(quilogramas, "gramas");
        System.out.printf("%.2f quilogramas equivalem a %.2f gramas%n", quilogramas, gramas);

        int horas = 3;
        int minutos = conversor.converter(horas);
        System.out.printf("%d horas equivalem a %d minutos%n", horas, minutos);
    }
}