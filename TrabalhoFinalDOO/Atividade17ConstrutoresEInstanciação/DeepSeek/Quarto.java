package TrabalhoFinalDOO.Atividade17ConstrutoresEInstanciação.DeepSeek;

// Arquivo: Quarto.java

public class Quarto {
    private int numero;
    private String tipo;
    private double precoDaDiaria;
    private boolean ocupado;

    public Quarto(int numero, String tipo, double precoDaDiaria) {
        this.numero = numero;
        this.tipo = tipo;
        this.precoDaDiaria = precoDaDiaria;
        this.ocupado = false;
    }

    public void exibirInformacoes() {
        System.out.println("Número: " + numero);
        System.out.println("Tipo: " + tipo);
        System.out.println("Preço da diária: R$ " + precoDaDiaria);

        if (ocupado) {
            System.out.println("Situação: Ocupado");
        } else {
            System.out.println("Situação: Disponível");
        }

        System.out.println();
    }

    public void reservar() {
        if (ocupado) {
            System.out.println("O quarto " + numero + " já está ocupado.");
            return;
        }

        ocupado = true;
        System.out.println("Quarto " + numero + " reservado com sucesso.");
    }

    public void liberar() {
        if (!ocupado) {
            System.out.println("O quarto " + numero + " já está disponível.");
            return;
        }

        ocupado = false;
        System.out.println("Quarto " + numero + " liberado com sucesso.");
    }

    public double calcularPrecoDaEstadia(int quantidadeDeDiarias) {
        if (quantidadeDeDiarias <= 0) {
            System.out.println("Quantidade de diárias inválida.");
            return 0;
        }

        return precoDaDiaria * quantidadeDeDiarias;
    }

    public int getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public double getPrecoDaDiaria() {
        return precoDaDiaria;
    }

    public boolean estaOcupado() {
        return ocupado;
    }
}