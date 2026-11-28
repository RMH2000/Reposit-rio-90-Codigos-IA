package TrabalhoFinalDOO.Atividade04EncapsulamentoEModificadoresDeAcesso.DeepSeek.app;


import TrabalhoFinalDOO.Atividade04EncapsulamentoEModificadoresDeAcesso.DeepSeek.model.ContaBancaria;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria("Ana Silva", "12345-6", 500.00);
        ContaBancaria conta2 = new ContaBancaria("Bruno Souza", "98765-4", 0.00);

        System.out.println("=== Conta 1 ===");
        conta1.exibirInformacoes();

        System.out.println("Titular da conta 1: " + conta1.getTitular());
        System.out.println("Número da conta 1: " + conta1.getNumeroDaConta());
        System.out.println("Saldo da conta 1: R$ " + conta1.getSaldo());
        System.out.println();

        System.out.println("=== Operações na conta 1 ===");
        conta1.depositar(200.00);
        conta1.depositar(-50.00);
        conta1.sacar(100.00);
        conta1.sacar(1000.00);
        conta1.sacar(-10.00);
        System.out.println();

        conta1.exibirInformacoes();

        System.out.println("=== Conta 2 ===");
        conta2.exibirInformacoes();

        System.out.println("=== Operações na conta 2 ===");
        conta2.depositar(300.00);
        conta2.sacar(150.00);
        System.out.println();

        conta2.exibirInformacoes();
    }
}