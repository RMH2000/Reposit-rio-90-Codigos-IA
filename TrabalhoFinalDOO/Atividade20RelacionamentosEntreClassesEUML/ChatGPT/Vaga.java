package TrabalhoFinalDOO.Atividade20RelacionamentosEntreClassesEUML.ChatGPT;

public class Vaga {
    private int numero;
    private String tipo;
    private boolean ocupada;
    private Veiculo veiculo;

    public Vaga(int numero, String tipo) {
        this.numero = numero;
        this.tipo = tipo;
        this.ocupada = false;
        this.veiculo = null;
    }

    public boolean ocupar(Veiculo veiculo) {
        if (ocupada || veiculo == null) {
            return false;
        }

        this.veiculo = veiculo;
        this.ocupada = true;
        return true;
    }

    public void liberar() {
        this.veiculo = null;
        this.ocupada = false;
    }

    public boolean estaDisponivel() {
        return !ocupada;
    }

    public int getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public boolean isOcupada() {
        return ocupada;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }
}