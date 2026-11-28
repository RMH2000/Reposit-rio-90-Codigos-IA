package TrabalhoFinalDOO.Atividade17ConstrutoresEInstanciação.ChatGPT;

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

    public void exibirInformacoes() {
        System.out.println("Número: " + numero);
        System.out.println("Tipo: " + tipo);
        System.out.println("Preço da diária: R$ " + precoDiaria);
        System.out.println("Estado: " + (ocupado ? "Ocupado" : "Disponível"));
        System.out.println("Preço de 3 diárias: R$ " + calcularEstadia(3));
        System.out.println("-------------------------");
    }

    public void reservar() {
        if (!ocupado) {
            ocupado = true;
            System.out.println("Quarto " + numero + " reservado com sucesso.");
        } else {
            System.out.println("Quarto " + numero + " já está ocupado.");
        }
    }

    public void liberar() {
        if (ocupado) {
            ocupado = false;
            System.out.println("Quarto " + numero + " liberado com sucesso.");
        } else {
            System.out.println("Quarto " + numero + " já está disponível.");
        }
    }

    public double calcularEstadia(int diarias) {
        if (diarias > 0) {
            return precoDiaria * diarias;
        }

        return 0;
    }
}