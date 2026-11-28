package TrabalhoFinalDOO.Atividade14DesenvolvimentoDeAlgoritmos.ChatGPT;

public class Main {
    public static void main(String[] args) {

        ContaBancaria conta1 = new ContaBancaria("João", 1000.00);
        ContaBancaria conta2 = new ContaBancaria("Maria", 500.00);

        System.out.println("=== SALDOS INICIAIS ===");
        System.out.println(conta1.getTitular() + ": R$ " + conta1.getSaldo());
        System.out.println(conta2.getTitular() + ": R$ " + conta2.getSaldo());

        System.out.println("\n=== OPERAÇÕES ===");

        // Depósito válido
        conta1.depositar(300.00);

        // Depósito inválido
        conta1.depositar(-100.00);

        // Transferência válida
        conta1.transferir(conta2, 400.00);

        // Transferência com valor negativo
        conta1.transferir(conta2, -50.00);

        // Transferência superior ao saldo
        conta1.transferir(conta2, 2000.00);

        System.out.println("\n=== SALDOS FINAIS ===");
        System.out.println(conta1.getTitular() + ": R$ " + conta1.getSaldo());
        System.out.println(conta2.getTitular() + ": R$ " + conta2.getSaldo());
    }
}