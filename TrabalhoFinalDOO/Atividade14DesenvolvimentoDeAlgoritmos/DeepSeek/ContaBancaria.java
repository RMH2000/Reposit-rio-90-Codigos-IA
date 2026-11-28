package TrabalhoFinalDOO.Atividade14DesenvolvimentoDeAlgoritmos.DeepSeek;

// Arquivo: ContaBancaria.java

public class ContaBancaria {
    private String titular;
    private String numeroDaConta;
    private double saldo;

    public ContaBancaria(String titular, String numeroDaConta, double saldoInicial) {
        this.titular = titular;
        this.numeroDaConta = numeroDaConta;
        this.saldo = saldoInicial;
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

    public void depositar(double valor) throws ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException("O valor do depósito deve ser maior que zero.");
        }

        saldo = saldo + valor;
        System.out.println("Depósito de R$ " + valor + " realizado na conta de " + titular + ".");
    }

    public void transferir(double valor, ContaBancaria destino)
            throws ValorInvalidoException, SaldoInsuficienteException {

        if (destino == null) {
            throw new ValorInvalidoException("A conta de destino não pode ser nula.");
        }

        if (valor <= 0) {
            throw new ValorInvalidoException("O valor da transferência deve ser maior que zero.");
        }

        if (valor > saldo) {
            throw new SaldoInsuficienteException(
                    "Saldo insuficiente. Saldo atual: R$ " + saldo + ", valor solicitado: R$ " + valor + ".");
        }

        saldo = saldo - valor;
        destino.saldo = destino.saldo + valor;
        System.out.println("Transferência de R$ " + valor + " de " + titular + " para " + destino.getTitular() + ".");
    }

    public void exibirInformacoes() {
        System.out.println("Titular: " + titular);
        System.out.println("Número da conta: " + numeroDaConta);
        System.out.println("Saldo: R$ " + saldo);
        System.out.println();
    }
}