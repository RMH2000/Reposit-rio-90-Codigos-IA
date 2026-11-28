package TrabalhoFinalDOO.Atividade20RelacionamentosEntreClassesEUML.DeepSeek;

// Estacionamento.java
import java.util.ArrayList;

public class Estacionamento {
    private String nome;
    private String endereco;
    private ArrayList<Vaga> vagas;

    public Estacionamento(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
        this.vagas = new ArrayList<Vaga>();
    }

    public void cadastrarVaga(Vaga vaga) {
        if (vaga == null) {
            System.out.println("Vaga inválida.");
            return;
        }
        vagas.add(vaga);
        System.out.println("Vaga " + vaga.getNumero() + " cadastrada.");
    }

    public Vaga buscarVaga(int numero) {
        for (int i = 0; i < vagas.size(); i++) {
            if (vagas.get(i).getNumero() == numero) {
                return vagas.get(i);
            }
        }
        return null;
    }

    public Vaga buscarVagaDoVeiculo(String placa) {
        for (int i = 0; i < vagas.size(); i++) {
            Vaga v = vagas.get(i);
            if (v.estaOcupada() && v.getVeiculo().getPlaca().equals(placa)) {
                return v;
            }
        }
        return null;
    }

    public void registrarEntrada(Veiculo veiculo, int numeroDaVaga) {
        if (veiculo == null) {
            System.out.println("Veículo inválido.");
            return;
        }
        if (buscarVagaDoVeiculo(veiculo.getPlaca()) != null) {
            System.out.println("O veículo já está estacionado.");
            return;
        }
        Vaga vaga = buscarVaga(numeroDaVaga);
        if (vaga == null) {
            System.out.println("Vaga " + numeroDaVaga + " não encontrada.");
            return;
        }
        vaga.ocupar(veiculo);
    }

    public void registrarSaida(int numeroDaVaga) {
        Vaga vaga = buscarVaga(numeroDaVaga);
        if (vaga == null) {
            System.out.println("Vaga " + numeroDaVaga + " não encontrada.");
            return;
        }
        vaga.liberar();
    }

    public void consultarVagasDisponiveis() {
        System.out.println("=== Vagas disponíveis ===");
        boolean encontrou = false;
        for (int i = 0; i < vagas.size(); i++) {
            if (!vagas.get(i).estaOcupada()) {
                vagas.get(i).exibirInformacoes();
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhuma vaga disponível.");
            System.out.println();
        }
    }

    public void listarVeiculosEstacionados() {
        System.out.println("=== Veículos estacionados ===");
        boolean encontrou = false;
        for (int i = 0; i < vagas.size(); i++) {
            Vaga v = vagas.get(i);
            if (v.estaOcupada()) {
                System.out.println("Vaga " + v.getNumero() + ":");
                v.getVeiculo().exibirInformacoes();
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum veículo estacionado.");
            System.out.println();
        }
    }
}