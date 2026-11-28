package TrabalhoFinalDOO.Atividade20RelacionamentosEntreClassesEUML.ChatGPT;

public class Main {
    public static void main(String[] args) {
        Estacionamento estacionamento = new Estacionamento(
                "Estacionamento Central",
                "Rua Principal, 100"
        );

        estacionamento.cadastrarVaga(new Vaga(1, "Carro"));
        estacionamento.cadastrarVaga(new Vaga(2, "Carro"));
        estacionamento.cadastrarVaga(new Vaga(3, "Motocicleta"));
        estacionamento.cadastrarVaga(new Vaga(4, "Carro"));

        Veiculo veiculo1 = new Veiculo("ABC1234", "Fiat Uno", "Carlos");
        Veiculo veiculo2 = new Veiculo("DEF5678", "Honda Civic", "Mariana");
        Veiculo veiculo3 = new Veiculo("GHI9012", "Honda CG", "Pedro");

        estacionamento.registrarEntrada(veiculo1, 1);
        estacionamento.registrarEntrada(veiculo2, 2);
        estacionamento.registrarEntrada(veiculo3, 3);

        estacionamento.consultarVagasDisponiveis();

        estacionamento.listarVeiculosEstacionados();

        estacionamento.registrarSaida("ABC1234");

        estacionamento.consultarVagasDisponiveis();

        estacionamento.listarVeiculosEstacionados();
    }
}