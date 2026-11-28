package TrabalhoFinalDOO.Atividade23MultiplicidadeERelacionamentosEntreClasses.DeepSeek;

// Arquivo: Main.java

public class Main {
    public static void main(String[] args) {
        Campeonato campeonato = new Campeonato("Campeonato Brasileiro");

        Equipe equipe1 = new Equipe("Falcões FC", "São Paulo");
        Equipe equipe2 = new Equipe("Tigres EC", "Rio de Janeiro");
        Equipe equipe3 = new Equipe("Águias United", "Belo Horizonte");

        System.out.println("=== Cadastrando equipes ===");
        campeonato.cadastrarEquipe(equipe1);
        campeonato.cadastrarEquipe(equipe2);
        campeonato.cadastrarEquipe(equipe3);
        System.out.println();

        System.out.println("=== Tentando cadastrar equipe duplicada ===");
        Equipe equipeDuplicada = new Equipe("Falcões FC", "Curitiba");
        campeonato.cadastrarEquipe(equipeDuplicada);
        System.out.println();

        Jogador jogador1 = new Jogador("Carlos", 24, "Atacante");
        Jogador jogador2 = new Jogador("Rafael", 28, "Goleiro");
        Jogador jogador3 = new Jogador("Bruno", 22, "Zagueiro");
        Jogador jogador4 = new Jogador("Diego", 30, "Meio-campo");
        Jogador jogador5 = new Jogador("Felipe", 26, "Lateral");

        System.out.println("=== Adicionando jogadores às equipes ===");
        equipe1.adicionarJogador(jogador1);
        equipe1.adicionarJogador(jogador2);
        equipe2.adicionarJogador(jogador3);
        equipe2.adicionarJogador(jogador4);
        equipe3.adicionarJogador(jogador5);
        System.out.println();

        System.out.println("=== Consultando jogadores da equipe 1 ===");
        equipe1.consultarJogadores();

        System.out.println("=== Consultando jogadores da equipe 2 ===");
        equipe2.consultarJogadores();

        System.out.println("=== Listando todas as equipes participantes ===");
        campeonato.listarEquipes();

        System.out.println("=== Quantidade de jogadores por equipe ===");
        campeonato.consultarQuantidadeDeJogadoresPorEquipe();

        System.out.println("=== Buscando equipe pelo nome \"Tigres EC\" ===");
        Equipe encontrada = campeonato.buscarEquipe("Tigres EC");

        if (encontrada != null) {
            encontrada.exibirInformacoes();
        } else {
            System.out.println("Equipe não encontrada.");
            System.out.println();
        }

        System.out.println("=== Buscando equipe inexistente ===");
        Equipe naoEncontrada = campeonato.buscarEquipe("Leões FC");

        if (naoEncontrada != null) {
            naoEncontrada.exibirInformacoes();
        } else {
            System.out.println("Equipe não encontrada.");
            System.out.println();
        }
    }
}