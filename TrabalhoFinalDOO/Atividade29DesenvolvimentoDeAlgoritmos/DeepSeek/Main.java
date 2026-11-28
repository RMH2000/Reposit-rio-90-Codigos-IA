package TrabalhoFinalDOO.Atividade29DesenvolvimentoDeAlgoritmos.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        Competicao competicao = new Competicao("Olimpíada de Programação");

        Competidor competidor1 = new Competidor("Ana", 101, 87.5);
        Competidor competidor2 = new Competidor("Bruno", 102, 92.0);
        Competidor competidor3 = new Competidor("Carla", 103, 78.5);
        Competidor competidor4 = new Competidor("Diego", 104, 95.0);
        Competidor competidor5 = new Competidor("Elisa", 105, 68.0);

        System.out.println("=== Cadastrando competidores ===");
        competicao.cadastrarCompetidor(competidor1);
        competicao.cadastrarCompetidor(competidor2);
        competicao.cadastrarCompetidor(competidor3);
        competicao.cadastrarCompetidor(competidor4);
        competicao.cadastrarCompetidor(competidor5);
        System.out.println();

        System.out.println("=== Tentando cadastrar competidor com ID repetido ===");
        Competidor repetido = new Competidor("Fábio", 101, 80.0);
        competicao.cadastrarCompetidor(repetido);
        System.out.println();

        System.out.println("=== Total de competidores cadastrados ===");
        System.out.println("Total: " + competicao.quantidadeDeCompetidores());
        System.out.println();

        System.out.println("=== Buscando competidor pelo ID 103 ===");
        Competidor encontrado = competicao.buscarCompetidor(103);

        if (encontrado != null) {
            encontrado.exibirInformacoes();
        } else {
            System.out.println("Competidor não encontrado.");
            System.out.println();
        }

        System.out.println("=== Buscando competidor por ID inexistente (999) ===");
        Competidor naoEncontrado = competicao.buscarCompetidor(999);

        if (naoEncontrado != null) {
            naoEncontrado.exibirInformacoes();
        } else {
            System.out.println("Competidor não encontrado.");
            System.out.println();
        }

        System.out.println("=== Competidor com maior pontuação ===");
        Competidor maior = competicao.obterCompetidorComMaiorPontuacao();

        if (maior != null) {
            maior.exibirInformacoes();
        }

        System.out.println("=== Competidor com menor pontuação ===");
        Competidor menor = competicao.obterCompetidorComMenorPontuacao();

        if (menor != null) {
            menor.exibirInformacoes();
        }

        System.out.println("=== Média das pontuações ===");
        System.out.println("Média: " + String.format("%.2f", competicao.calcularMediaDasPontuacoes()));
        System.out.println();

        System.out.println("=== Competidores ordenados por pontuação (decrescente) ===");
        java.util.ArrayList<Competidor> ordenados = competicao.obterCompetidoresOrdenadosPorPontuacao();

        for (int i = 0; i < ordenados.size(); i++) {
            Competidor atual = ordenados.get(i);
            System.out.println(atual.getNome() + " - "
                    + String.format("%.2f", atual.getPontuacao()));
        }

        System.out.println();

        System.out.println("=== Classificação final ===");
        competicao.exibirClassificacaoFinal();
    }
}