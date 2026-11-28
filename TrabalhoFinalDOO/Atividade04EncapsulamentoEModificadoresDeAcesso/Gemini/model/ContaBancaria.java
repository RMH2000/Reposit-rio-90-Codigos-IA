package TrabalhoFinalDOO.Atividade04EncapsulamentoEModificadoresDeAcesso.Gemini.model;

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
            this.saldo = 0.0;
        }
    }

    public boolean depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            return true;
        }
        return false;
    }

    public boolean sacar(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
            return true;
        }
        return false;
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
}
