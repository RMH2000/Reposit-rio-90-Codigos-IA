package TrabalhoFinalDOO.Atividade17ConstrutoresEInstanciação.Gemini;

public class Quarto {
    private int numero;
    private String tipo;
    private double precoDiaria;
    private boolean ocupado;

    public Quarto(int numero, String tipo, double precoDiaria) {
        this.numero = numero;
        this.tipo = tipo;
        this.precoDiaria = precoDiaria;
        this.ocupado = false;
    }

    public boolean reservar() {
        if (!this.ocupado) {
            this.ocupado = true;
            return true;
        }
        return false;
    }

    public void liberar() {
        this.ocupado = false;
    }

    public double calcularPrecoEstadia(int quantidadeDiarias) {
        if (quantidadeDiarias <= 0) {
            return 0.0;
        }
        return this.precoDiaria * quantidadeDiarias;
    }

    public void exibirInformacoes() {
        String status = this.ocupado ? "Ocupado" : "Disponível";
        System.out.println("Quarto Nº: " + this.numero);
        System.out.println("Tipo: " + this.tipo);
        System.out.printf("Preço da Diária: R$ %.2f%n", this.precoDiaria);
        System.out.println("Status: " + status);
        System.out.println("--------------------------------");
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecoDiaria() {
        return precoDiaria;
    }

    public void setPrecoDiaria(double precoDiaria) {
        this.precoDiaria = precoDiaria;
    }

    public boolean isOcupado() {
        return ocupado;
    }
}