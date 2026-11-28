package TrabalhoFinalDOO.Atividade20RelacionamentosEntreClassesEUML.DeepSeek;

public class Main {
    public static void main(String[] args) {
        Estacionamento estacionamento = new Estacionamento(
                "Estacionamento Central", "Rua das Flores, 100");

        Vaga vaga1 = new Vaga(1, "Carro");
        Vaga vaga2 = new Vaga(2, "Carro");
        Vaga vaga3 = new Vaga(3, "Moto");
        Vaga vaga4 = new Vaga(4, "Carro");

        System.out.println("=== Cadastrando vagas ===");
        estacionamento.cadastrarVaga(vaga1);
        estacionamento.cadastrarVaga(vaga2);
        estacionamento.cadastrarVaga(vaga3);
        estacionamento.cadastrarVaga(vaga4);
        System.out.println();

        Veiculo veiculo1 = new Veiculo("ABC-1234", "Fiat Uno", "João");
        Veiculo veiculo2 = new Veiculo("XYZ-5678", "Honda Civic", "Maria");
        Veiculo veiculo3 = new Veiculo("MOT-9012", "Yamaha Factor", "Carlos");

        System.out.println("=== Registrando entradas ===");
        estacionamento.registrarEntrada(veiculo1, 1);
        estacionamento.registrarEntrada(veiculo2, 2);
        estacionamento.registrarEntrada(veiculo3, 3);
        System.out.println();

        System.out.println("=== Tentando estacionar veículo já estacionado ===");
        estacionamento.registrarEntrada(veiculo1, 4);
        System.out.println();

        System.out.println("=== Tentando estacionar em vaga ocupada ===");
        Veiculo veiculo4 = new Veiculo("DEF-3456", "Ford Ka", "Ana");
        estacionamento.registrarEntrada(veiculo4, 1);
        System.out.println();

        System.out.println("=== Consultando vagas disponíveis ===");
        estacionamento.consultarVagasDisponiveis();

        System.out.println("=== Listando veículos estacionados ===");
        estacionamento.listarVeiculosEstacionados();

        System.out.println("=== Registrando saída da vaga 2 ===");
        estacionamento.registrarSaida(2);
        System.out.println();

        System.out.println("=== Registrando entrada na vaga 2 ===");
        estacionamento.registrarEntrada(veiculo4, 2);
        System.out.println();

        System.out.println("=== Listando veículos estacionados após mudanças ===");
        estacionamento.listarVeiculosEstacionados();

        System.out.println("=== Consultando vagas disponíveis após mudanças ===");
        estacionamento.consultarVagasDisponiveis();
    }
}