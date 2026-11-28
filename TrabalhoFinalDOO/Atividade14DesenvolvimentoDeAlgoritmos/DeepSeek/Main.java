package TrabalhoFinalDOO.Atividade14DesenvolvimentoDeAlgoritmos.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        ContaBancaria contaOrigem = new ContaBancaria("Ana Silva", "12345-6", 500.00);
        ContaBancaria contaDestino = new ContaBancaria("Bruno Souza", "98765-4", 200.00);

        System.out.println("=== Estado inicial ===");
        contaOrigem.exibirInformacoes();
        contaDestino.exibirInformacoes();

        System.out.println("=== Transferência válida ===");
        try {
            contaOrigem.transferir(150.00, contaDestino);
        } catch (ValorInvalidoException e) {
            System.out.println("Erro de valor: " + e.getMessage());
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro de saldo: " + e.getMessage());
        } finally {
            System.out.println("Operação de transferência finalizada.");
            System.out.println();
        }

        System.out.println("=== Transferência com valor negativo ===");
        try {
            contaOrigem.transferir(-50.00, contaDestino);
        } catch (ValorInvalidoException e) {
            System.out.println("Erro de valor: " + e.getMessage());
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro de saldo: " + e.getMessage());
        } finally {
            System.out.println("Operação de transferência finalizada.");
            System.out.println();
        }

        System.out.println("=== Transferência acima do saldo ===");
        try {
            contaOrigem.transferir(1000.00, contaDestino);
        } catch (ValorInvalidoException e) {
            System.out.println("Erro de valor: " + e.getMessage());
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro de saldo: " + e.getMessage());
        } finally {
            System.out.println("Operação de transferência finalizada.");
            System.out.println();
        }

        System.out.println("=== Depósito inválido ===");
        try {
            contaOrigem.depositar(-10.00);
        } catch (ValorInvalidoException e) {
            System.out.println("Erro de valor: " + e.getMessage());
        } finally {
            System.out.println("Operação de depósito finalizada.");
            System.out.println();
        }

        System.out.println("=== Depósito válido ===");
        try {
            contaOrigem.depositar(300.00);
        } catch (ValorInvalidoException e) {
            System.out.println("Erro de valor: " + e.getMessage());
        } finally {
            System.out.println("Operação de depósito finalizada.");
            System.out.println();
        }

        System.out.println("=== Estado final ===");
        contaOrigem.exibirInformacoes();
        contaDestino.exibirInformacoes();
    }
}