package TrabalhoFinalDOO.Atividade09AgregaçãoEComposição.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        int resultadoInteiroDoisNumeros = calculadora.somar(10, 20);
        int resultadoInteiroTresNumeros = calculadora.somar(10, 20, 30);
        double resultadoDecimal = calculadora.somar(2.5, 3.7);

        System.out.println("Soma de dois números inteiros: " + resultadoInteiroDoisNumeros);
        System.out.println("Soma de três números inteiros: " + resultadoInteiroTresNumeros);
        System.out.println("Soma de dois números decimais: " + resultadoDecimal);
    }
}