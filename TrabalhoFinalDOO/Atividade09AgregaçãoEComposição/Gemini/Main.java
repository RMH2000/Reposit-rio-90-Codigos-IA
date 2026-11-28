package TrabalhoFinalDOO.Atividade09AgregaçãoEComposição.Gemini;

public class Main {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        int resultadoDoisInteiros = calculadora.somar(10, 25);
        int resultadoTresInteiros = calculadora.somar(5, 15, 30);
        double resultadoDoisDecimais = calculadora.somar(12.5, 7.3);

        System.out.println("Soma de dois inteiros (10 + 25): " + resultadoDoisInteiros);
        System.out.println("Soma de três inteiros (5 + 15 + 30): " + resultadoTresInteiros);
        System.out.printf("Soma de dois decimais (12.5 + 7.3): %.2f%n", resultadoDoisDecimais);
    }
}