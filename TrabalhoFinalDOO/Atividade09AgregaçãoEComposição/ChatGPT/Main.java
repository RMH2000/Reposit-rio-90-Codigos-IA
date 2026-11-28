package TrabalhoFinalDOO.Atividade09AgregaçãoEComposição.ChatGPT;

public class Main {
    public static void main(String[] args) {

        Calculadora calculadora = new Calculadora();

        int resultado1 = calculadora.somar(10, 20);
        int resultado2 = calculadora.somar(10, 20, 30);
        double resultado3 = calculadora.somar(10.5, 20.7);

        System.out.println("Soma de dois inteiros: " + resultado1);
        System.out.println("Soma de três inteiros: " + resultado2);
        System.out.println("Soma de dois decimais: " + resultado3);
    }
}