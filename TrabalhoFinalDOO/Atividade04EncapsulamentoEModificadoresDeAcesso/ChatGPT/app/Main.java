package TrabalhoFinalDOO.Atividade04EncapsulamentoEModificadoresDeAcesso.ChatGPT.app;

import TrabalhoFinalDOO.Atividade04EncapsulamentoEModificadoresDeAcesso.ChatGPT.modelo.ContaBancaria;

public class Main {
    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria("João Silva", 12345, 1000.0);

        System.out.println("=== DADOS DA CONTA ===");
        System.out.println("Titular: " + conta.getTitular());
        System.out.println("Número da conta: " + conta.getNumeroConta());
        System.out.println("Saldo: R$ " + conta.getSaldo());

        System.out.println("\n=== OPERAÇÕES BANCÁRIAS ===");

        conta.depositar(500.0);
        conta.sacar(200.0);
        conta.depositar(-100.0);
        conta.sacar(2000.0);

        System.out.println("\n=== SALDO FINAL ===");
        System.out.println("Saldo: R$ " + conta.getSaldo());
    }
}