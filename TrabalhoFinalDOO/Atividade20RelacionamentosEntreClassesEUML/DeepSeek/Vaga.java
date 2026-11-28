package TrabalhoFinalDOO.Atividade20RelacionamentosEntreClassesEUML.DeepSeek;

// Vaga.java
public class Vaga {
    private int numero;
    private String tipo;
    private Veiculo veiculo;

    public Vaga(int numero, String tipo) {
        this.numero = numero;
        this.tipo = tipo;
        this.veiculo = null;
    }

    public int getNumero() { return numero; }
    public String getTipo() { return tipo; }
    public Veiculo getVeiculo() { return veiculo; }

    public boolean estaOcupada() {
        return veiculo != null;
    }

    public boolean ocupar(Veiculo veiculo) {
        if (estaOcupada()) {
            System.out.println("A vaga " + numero + " já está ocupada.");
            return false;
        }
        if (veiculo == null) {
            System.out.println("Veículo inválido.");
            return false;
        }
        this.veiculo = veiculo;
        System.out.println("Vaga " + numero + " ocupada pelo veículo de placa " + veiculo.getPlaca() + ".");
        return true;
    }

    public Veiculo liberar() {
        if (!estaOcupada()) {
            System.out.println("A vaga " + numero + " já está livre.");
            return null;
        }
        Veiculo veiculoLiberado = this.veiculo;
        this.veiculo = null;
        System.out.println("Vaga " + numero + " liberada.");
        return veiculoLiberado;
    }

    public void exibirInformacoes() {
        System.out.println("Número: " + numero);
        System.out.println("Tipo: " + tipo);
        if (estaOcupada()) {
            System.out.println("Situação: Ocupada");
            System.out.println("Veículo: " + veiculo.getPlaca() + " - " + veiculo.getModelo());
        } else {
            System.out.println("Situação: Disponível");
        }
        System.out.println();
    }
}
