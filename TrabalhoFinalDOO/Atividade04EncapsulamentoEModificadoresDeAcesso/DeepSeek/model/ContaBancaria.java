package TrabalhoFinalDOO.Atividade04EncapsulamentoEModificadoresDeAcesso.DeepSeek.model;


public class ContaBancaria {
    private String titular;
    private String numeroDaConta;
    private double saldo;

    public ContaBancaria(String titular, String numeroDaConta, double saldoInicial) {
        this.titular = titular;
        this.numeroDaConta = numeroDaConta;

        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = 0;
            System.out.println("Saldo inicial inválido. O saldo foi definido como 0.");
        }
    }

    public String getTitular() {
        return titular;
    }

    public String getNumeroDaConta() {
        return numeroDaConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Depósito inválido. O valor deve ser maior que zero.");
            return;
        }

        saldo = saldo + valor;
        System.out.println("Depósito de R$ " + valor + " realizado com sucesso.");
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Saque inválido. O valor deve ser maior que zero.");
            return;
        }

        if (valor > saldo) {
            System.out.println("Saque inválido. Saldo insuficiente.");
            return;
        }

        saldo = saldo - valor;
        System.out.println("Saque de R$ " + valor + " realizado com sucesso.");
    }

    public void exibirInformacoes() {
        System.out.println("Titular: " + titular);
        System.out.println("Número da conta: " + numeroDaConta);
        System.out.println("Saldo: R$ " + saldo);
        System.out.println();
    }
}