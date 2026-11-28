package TrabalhoFinalDOO.Atividade30TratamentoDeExceções.ChatGPT;

import java.util.ArrayList;

public class Locadora {
    private ArrayList<Veiculo> veiculos;

    public Locadora() {
        veiculos = new ArrayList<>();
    }

    public void cadastrarVeiculo(Veiculo veiculo) {
        if (veiculo != null) {
            veiculos.add(veiculo);
        }
    }

    public Veiculo buscarVeiculo(String placa) {
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getPlaca().equalsIgnoreCase(placa)) {
                return veiculo;
            }
        }

        return null;
    }

    public Locacao realizarLocacao(String placa, int quantidadeDiarias)
            throws LocacaoInvalidaException {

        Veiculo veiculo = buscarVeiculo(placa);

        if (veiculo == null) {
            throw new LocacaoInvalidaException(
                "Não existe veículo cadastrado com essa placa."
            );
        }

        return new Locacao(veiculo, quantidadeDiarias);
    }
}