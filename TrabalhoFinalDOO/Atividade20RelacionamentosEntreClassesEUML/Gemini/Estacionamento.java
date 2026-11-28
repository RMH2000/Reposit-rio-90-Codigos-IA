package TrabalhoFinalDOO.Atividade20RelacionamentosEntreClassesEUML.Gemini;

import java.util.ArrayList;

public class Estacionamento {
    private String nome;
    private String endereco;
    private ArrayList<Vaga> vagas;

    public Estacionamento(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
        this.vagas = new ArrayList<>();
    }

    public void cadastrarVaga(Vaga vaga) {
        if (vaga != null) {
            for (Vaga v : this.vagas) {
                if (v.getNumero() == vaga.getNumero()) {
                    System.out.println("Erro: Já existe uma vaga com o número " + vaga.getNumero() + ".");
                    return;
                }
            }
            this.vagas.add(vaga);
        }
    }

    private boolean isVeiculoJaEstacionado(String placa) {
        for (Vaga vaga : this.vagas) {
            if (vaga.isOcupada() && vaga.getVeiculoEstacionado().getPlaca().equalsIgnoreCase(placa)) {
                return true;
            }
        }
        return false;
    }

    public boolean registrarEntrada(Veiculo veiculo, int numeroVaga) {
        if (veiculo == null) {
            return false;
        }

        if (isVeiculoJaEstacionado(veiculo.getPlaca())) {
            System.out.println("Erro: O veículo de placa " + veiculo.getPlaca() + " já está estacionado.");
            return false;
        }

        for (Vaga vaga : this.vagas) {
            if (vaga.getNumero() == numeroVaga) {
                if (vaga.ocupar(veiculo)) {
                    System.out.println("Entrada registrada: Veículo " + veiculo.getPlaca() + " estacionado na vaga " + numeroVaga + ".");
                    return true;
                } else {
                    System.out.println("Erro: A vaga " + numeroVaga + " já está ocupada.");
                    return false;
                }
            }
        }

        System.out.println("Erro: Vaga número " + numeroVaga + " não encontrada.");
        return false;
    }

    public boolean registrarSaida(String placa) {
        for (Vaga vaga : this.vagas) {
            if (vaga.isOcupada() && vaga.getVeiculoEstacionado().getPlaca().equalsIgnoreCase(placa)) {
                vaga.liberar();
                System.out.println("Saída registrada: Veículo " + placa + " liberou a vaga " + vaga.getNumero() + ".");
                return true;
            }
        }
        System.out.println("Erro: Veículo de placa " + placa + " não encontrado no estacionamento.");
        return false;
    }

    public void consultarVagasDisponiveis() {
        System.out.println("=== Vagas Disponíveis - " + this.nome + " ===");
        boolean encontrouDisponivel = false;
        for (Vaga vaga : this.vagas) {
            if (!vaga.isOcupada()) {
                vaga.exibirInformacoes();
                encontrouDisponivel = true;
            }
        }
        if (!encontrouDisponivel) {
            System.out.println("Nenhuma vaga disponível no momento.");
        }
        System.out.println("--------------------------------------------------");
    }

    public void listarVeiculosEstacionados() {
        System.out.println("=== Veículos Estacionados - " + this.nome + " (" + this.endereco + ") ===");
        boolean encontrouVeiculo = false;
        for (Vaga vaga : this.vagas) {
            if (vaga.isOcupada()) {
                System.out.print("Vaga " + vaga.getNumero() + " (" + vaga.getTipo() + ") -> ");
                vaga.getVeiculoEstacionado().exibirInformacoes();
                encontrouVeiculo = true;
            }
        }
        if (!encontrouVeiculo) {
            System.out.println("Nenhum veículo estacionado no momento.");
        }
        System.out.println("--------------------------------------------------");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public ArrayList<Vaga> getVagas() {
        return vagas;
    }
}