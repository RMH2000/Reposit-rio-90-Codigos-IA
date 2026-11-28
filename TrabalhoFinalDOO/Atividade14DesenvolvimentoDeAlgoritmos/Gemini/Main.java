package TrabalhoFinalDOO.Atividade14DesenvolvimentoDeAlgoritmos.Gemini;

public class Main {
    public static void main(String[] args) {
        ContaBancaria contaOrigem = new ContaBancaria("João Silva", 1000.00);
        ContaBancaria contaDestino = new ContaBancaria("Maria Santos", 500.00);

        System.out.printf("Saldo inicial %s: R$ %.2f%n", contaOrigem.getTitular(), contaOrigem.getSaldo());
        System.out.printf("Saldo inicial %s: R$ %.2f%n", contaDestino.getTitular(), contaDestino.getSaldo());
        System.out.println("--------------------------------------------------");

        try {
            System.out.println("Tentando transferir R$ 300,00...");
            contaOrigem.transferir(contaDestino, 300.00);
            System.out.println("Transferência realizada com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro na operação: " + e.getMessage());
        } finally {
            System.out.printf("Saldo atual %s: R$ %.2f%n", contaOrigem.getTitular(), contaOrigem.getSaldo());
            System.out.printf("Saldo atual %s: R$ %.2f%n", contaDestino.getTitular(), contaDestino.getSaldo());
            System.out.println("--------------------------------------------------");
        }

        try {
            System.out.println("Tentando transferir R$ 2000,00 (acima do saldo)...");
            contaOrigem.transferir(contaDestino, 2000.00);
            System.out.println("Transferência realizada com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro na operação: " + e.getMessage());
        } finally {
            System.out.printf("Saldo atual %s: R$ %.2f%n", contaOrigem.getTitular(), contaOrigem.getSaldo());
            System.out.printf("Saldo atual %s: R$ %.2f%n", contaDestino.getTitular(), contaDestino.getSaldo());
            System.out.println("--------------------------------------------------");
        }

        try {
            System.out.println("Tentando transferir R$ -50,00 (valor negativo)...");
            contaOrigem.transferir(contaDestino, -50.00);
            System.out.println("Transferência realizada com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro na operação: " + e.getMessage());
        } finally {
            System.out.printf("Saldo atual %s: R$ %.2f%n", contaOrigem.getTitular(), contaOrigem.getSaldo());
            System.out.printf("Saldo atual %s: R$ %.2f%n", contaDestino.getTitular(), contaDestino.getSaldo());
            System.out.println("--------------------------------------------------");
        }

        try {
            System.out.println("Tentando depositar R$ -100,00...");
            contaOrigem.depositar(-100.00);
            System.out.println("Depósito realizado com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro na operação: " + e.getMessage());
        } finally {
            System.out.printf("Saldo final %s: R$ %.2f%n", contaOrigem.getTitular(), contaOrigem.getSaldo());
            System.out.printf("Saldo final %s: R$ %.2f%n", contaDestino.getTitular(), contaDestino.getSaldo());
            System.out.println("--------------------------------------------------");
        }
    }
}