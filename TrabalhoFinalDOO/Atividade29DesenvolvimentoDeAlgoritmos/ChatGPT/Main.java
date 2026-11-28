package TrabalhoFinalDOO.Atividade29DesenvolvimentoDeAlgoritmos.ChatGPT;

public class Main {
    public static void main(String[] args) {
        Competicao competicao = new Competicao("Competição de Atletismo");

        Competidor c1 = new Competidor("Carlos", 101, 85.5);
        Competidor c2 = new Competidor("Mariana", 102, 92.0);
        Competidor c3 = new Competidor("Pedro", 103, 78.5);
        Competidor c4 = new Competidor("Ana", 104, 96.0);
        Competidor c5 = new Competidor("Lucas", 105, 88.0);

        System.out.println("=== CADASTRANDO COMPETIDORES ===");

        competicao.cadastrarCompetidor(c1);
        competicao.cadastrarCompetidor(c2);
        competicao.cadastrarCompetidor(c3);
        competicao.cadastrarCompetidor(c4);
        competicao.cadastrarCompetidor(c5);

        System.out.println("\n=== BUSCANDO COMPETIDOR ===");

        Competidor encontrado = competicao.buscarCompetidor(103);

        if (encontrado != null) {
            encontrado.apresentarInformacoes();
        } else {
            System.out.println("Competidor não encontrado.");
        }

        System.out.println("\n=== MAIOR PONTUAÇÃO ===");

        Competidor maior = competicao.identificarMaiorPontuacao();

        if (maior != null) {
            maior.apresentarInformacoes();
        }

        System.out.println("\n=== MENOR PONTUAÇÃO ===");

        Competidor menor = competicao.identificarMenorPontuacao();

        if (menor != null) {
            menor.apresentarInformacoes();
        }

        System.out.println("\n=== MÉDIA DAS PONTUAÇÕES ===");

        System.out.printf("Média: %.2f%n", competicao.calcularMediaPontuacoes());

        competicao.exibirClassificacaoFinal();
    }
}