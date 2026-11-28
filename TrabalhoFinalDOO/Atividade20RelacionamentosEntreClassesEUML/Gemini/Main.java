package TrabalhoFinalDOO.Atividade20RelacionamentosEntreClassesEUML.Gemini;

public class Main {
    public static void main(String[] args) {
        Estacionamento estacionamento = new Estacionamento("Estacionamento Central", "Av. Brasil, 500 - Centro");

        estacionamento.cadastrarVaga(new Vaga(1, "Comum"));
        estacionamento.cadastrarVaga(new Vaga(2, "Comum"));
        estacionamento.cadastrarVaga(new Vaga(3, "Preferencial"));
        estacionamento.cadastrarVaga(new Vaga(4, "Moto"));

        Veiculo veiculo1 = new Veiculo("ABC-1234", "Fiat Argo", "Carlos Eduardo");
        Veiculo veiculo2 = new Veiculo("XYZ-9876", "Honda Civic", "Juliana Martins");
        Veiculo veiculo3 = new Veiculo("MOTO-555", "Yamaha Factor", "Lucas Alves");

        estacionamento.consultarVagasDisponiveis();

        estacionamento.registrarEntrada(veiculo1, 1);
        estacionamento.registrarEntrada(veiculo2, 3);
        estacionamento.registrarEntrada(veiculo3, 4);

        estacionamento.registrarEntrada(veiculo1, 2);
        estacionamento.registrarEntrada(new Veiculo("DEF-4321", "VW Gol", "Mariana Souza"), 1);
        System.out.println("--------------------------------------------------");

        estacionamento.listarVeiculosEstacionados();
        estacionamento.consultarVagasDisponiveis();

        estacionamento.registrarSaida("XYZ-9876");
        estacionamento.registrarSaida("AAA-0000");
        System.out.println("--------------------------------------------------");

        estacionamento.listarVeiculosEstacionados();
        estacionamento.consultarVagasDisponiveis();
    }
}