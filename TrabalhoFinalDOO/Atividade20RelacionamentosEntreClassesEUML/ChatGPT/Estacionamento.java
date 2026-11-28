package TrabalhoFinalDOO.Atividade20RelacionamentosEntreClassesEUML.ChatGPT;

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
        for (Vaga vagaExistente : vagas) {
            if (vagaExistente.getNumero() == vaga.getNumero()) {
                System.out.println("Já existe uma vaga com esse número.");
                return;
            }
        }

        vagas.add(vaga);
        System.out.println("Vaga cadastrada com sucesso.");
    }

    public boolean registrarEntrada(Veiculo veiculo, int numeroVaga) {
        for (Vaga vaga : vagas) {
            if (vaga.getNumero() == numeroVaga) {
                if (!vaga.estaDisponivel()) {
                    System.out.println("Essa vaga já está ocupada.");
                    return false;
                }

                for (Vaga outraVaga : vagas) {
                    if (outraVaga.getVeiculo() != null &&
                        outraVaga.getVeiculo().getPlaca().equalsIgnoreCase(veiculo.getPlaca())) {
                        System.out.println("Esse veículo já está estacionado.");
                        return false;
                    }
                }

                vaga.ocupar(veiculo);
                System.out.println("Entrada registrada com sucesso.");
                return true;
            }
        }

        System.out.println("Vaga não encontrada.");
        return false;
    }

    public boolean registrarSaida(String placa) {
        for (Vaga vaga : vagas) {
            Veiculo veiculo = vaga.getVeiculo();

            if (veiculo != null && veiculo.getPlaca().equalsIgnoreCase(placa)) {
                vaga.liberar();
                System.out.println("Saída registrada com sucesso.");
                return true;
            }
        }

        System.out.println("Veículo não encontrado.");
        return false;
    }

    public void consultarVagasDisponiveis() {
        System.out.println("\nVagas disponíveis:");

        boolean encontrou = false;

        for (Vaga vaga : vagas) {
            if (vaga.estaDisponivel()) {
                System.out.println("Vaga " + vaga.getNumero() +
                        " - Tipo: " + vaga.getTipo());
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Não há vagas disponíveis.");
        }
    }

    public void listarVeiculosEstacionados() {
        System.out.println("\nVeículos estacionados:");

        boolean encontrou = false;

        for (Vaga vaga : vagas) {
            if (vaga.getVeiculo() != null) {
                System.out.println("\nVaga: " + vaga.getNumero());
                vaga.getVeiculo().exibirDados();
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Não há veículos estacionados.");
        }
    }
}