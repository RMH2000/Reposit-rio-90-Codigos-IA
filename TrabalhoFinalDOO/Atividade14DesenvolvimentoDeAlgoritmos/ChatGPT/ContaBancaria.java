package TrabalhoFinalDOO.Atividade14DesenvolvimentoDeAlgoritmos.ChatGPT;

public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        try {
            if (valor <= 0) {
                throw new IllegalArgumentException("O valor do depósito deve ser positivo.");
            }

            saldo += valor;
            System.out.println("Depósito realizado com sucesso.");

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());

        } finally {
            System.out.println("Operação de depósito finalizada.");
        }
    }

    public void transferir(ContaBancaria destino, double valor) {
        try {
            if (destino == null) {
                throw new IllegalArgumentException("Conta de destino inválida.");
            }

            if (valor <= 0) {
                throw new IllegalArgumentException("O valor da transferência deve ser positivo.");
            }

            if (valor > saldo) {
                throw new IllegalArgumentException("Saldo insuficiente.");
            }

            saldo -= valor;
            destino.saldo += valor;

            System.out.println("Transferência realizada com sucesso.");

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());

        } finally {
            System.out.println("Operação de transferência finalizada.");
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }
}