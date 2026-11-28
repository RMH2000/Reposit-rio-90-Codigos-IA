package TrabalhoFinalDOO.Atividade29DesenvolvimentoDeAlgoritmos.Gemini;

public class Main {
    public static void main(String[] args) {
        Competicao competicao = new Competicao("Olimpíada de Programação");

        competicao.cadastrarCompetidor(new Competidor("Ana Clara", 101, 85.5));
        competicao.cadastrarCompetidor(new Competidor("Bruno Ferreira", 102, 92.0));
        competicao.cadastrarCompetidor(new Competidor("Carlos Henrique", 103, 74.0));
        competicao.cadastrarCompetidor(new Competidor("Daniela Rocha", 104, 96.5));
        competicao.cadastrarCompetidor(new Competidor("Eduardo Lima", 105, 68.5));

        competicao.cadastrarCompetidor(new Competidor("Duplicado", 102, 50.0));
        System.out.println("--------------------------------------------------");

        int idBusca = 103;
        System.out.println("Buscando competidor com ID " + idBusca + ":");
        Competidor encontrado = competicao.buscarCompetidorPorId(idBusca);
        if (encontrado != null) {
            encontrado.exibirInformacoes();
        } else {
            System.out.println("Competidor não encontrado.");
        }
        System.out.println("--------------------------------------------------");

        Competidor maior = competicao.identificarMaiorPontuacao();
        if (maior != null) {
            System.out.print("Maior pontuação: ");
            maior.exibirInformacoes();
        }

        Competidor menor = competicao.identificarMenorPontuacao();
        if (menor != null) {
            System.out.print("Menor pontuação: ");
            menor.exibirInformacoes();
        }

        System.out.printf("Média das pontuações: %.2f%n", competicao.calcularMediaPontuacoes());
        System.out.println("--------------------------------------------------");

        competicao.exibirClassificacaoFinal();
    }
}