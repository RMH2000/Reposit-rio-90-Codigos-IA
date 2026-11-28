package TrabalhoFinalDOO.Atividade20RelacionamentosEntreClassesEUML.Gemini;

public class Vaga {
    private int numero;
    private String tipo;
    private boolean ocupada;
    private Veiculo veiculoEstacionado;

    public Vaga(int numero, String tipo) {
        this.numero = numero;
        this.tipo = tipo;
        this.ocupada = false;
        this.veiculoEstacionado = null;
    }

    public boolean ocupar(Veiculo veiculo) {
        if (!this.ocupada && veiculo != null) {
            this.veiculoEstacionado = veiculo;
            this.ocupada = true;
            return true;
        }
        return false;
    }

    public Veiculo liberar() {
        if (this.ocupada) {
            Veiculo veiculoQueSaiu = this.veiculoEstacionado;
            this.veiculoEstacionado = null;
            this.ocupada = false;
            return veiculoQueSaiu;
        }
        return null;
    }

    public void exibirInformacoes() {
        String status = this.ocupada ? "Ocupada (" + this.veiculoEstacionado.getPlaca() + ")" : "Disponível";
        System.out.println("Vaga Nº " + this.numero + " [" + this.tipo + "] - Status: " + status);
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

    public boolean isOcupada() {
        return ocupada;
    }

    public Veiculo getVeiculoEstacionado() {
        return veiculoEstacionado;
    }
}