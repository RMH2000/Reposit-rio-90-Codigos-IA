package TrabalhoFinalDOO.Atividade04EncapsulamentoEModificadoresDeAcesso.Gemini.app;

import TrabalhoFinalDOO.Atividade04EncapsulamentoEModificadoresDeAcesso.Gemini.model.ContaBancaria;;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria("Carlos Silva", "12345-6", 1000.00);
        ContaBancaria conta2 = new ContaBancaria("Ana Oliveira", "98765-4", -50.00);

        System.out.println("Titular: " + conta1.getTitular());
        System.out.println("Conta: " + conta1.getNumeroDaConta());
        System.out.printf("Saldo inicial: R$ %.2f%n", conta1.getSaldo());
        System.out.println("--------------------------------");

        System.out.println("Depósito de R$ 500,00: " + (conta1.depositar(500.00) ? "Sucesso" : "Falha"));
        System.out.println("Depósito de R$ -100,00: " + (conta1.depositar(-100.00) ? "Sucesso" : "Falha"));
        System.out.printf("Saldo atual: R$ %.2f%n", conta1.getSaldo());
        System.out.println("--------------------------------");

        System.out.println("Saque de R$ 300,00: " + (conta1.sacar(300.00) ? "Sucesso" : "Falha"));
        System.out.println("Saque de R$ 2000,00: " + (conta1.sacar(2000.00) ? "Sucesso" : "Falha"));
        System.out.println("Saque de R$ 0,00: " + (conta1.sacar(0.00) ? "Sucesso" : "Falha"));
        System.out.printf("Saldo final: R$ %.2f%n", conta1.getSaldo());
        System.out.println("--------------------------------");

        System.out.println("Titular: " + conta2.getTitular());
        System.out.println("Conta: " + conta2.getNumeroDaConta());
        System.out.printf("Saldo inicial (após tentativa negativa): R$ %.2f%n", conta2.getSaldo());
    }
}