package TrabalhoFinalDOO.Atividade23MultiplicidadeERelacionamentosEntreClasses.ChatGPT;

public class Main {
    public static void main(String[] args) {
        Campeonato campeonato = new Campeonato("Campeonato Municipal");

        Equipe equipe1 = new Equipe("Leões FC", "Manhuaçu");
        Equipe equipe2 = new Equipe("Tigres FC", "Reduto");
        Equipe equipe3 = new Equipe("Águias FC", "Manhumirim");

        campeonato.cadastrarEquipe(equipe1);
        campeonato.cadastrarEquipe(equipe2);
        campeonato.cadastrarEquipe(equipe3);

        equipe1.adicionarJogador(new Jogador("Carlos", 22, "Atacante"));
        equipe1.adicionarJogador(new Jogador("Pedro", 25, "Goleiro"));
        equipe1.adicionarJogador(new Jogador("Lucas", 21, "Meio-campo"));

        equipe2.adicionarJogador(new Jogador("Marcos", 24, "Zagueiro"));
        equipe2.adicionarJogador(new Jogador("João", 23, "Atacante"));

        equipe3.adicionarJogador(new Jogador("Rafael", 20, "Goleiro"));
        equipe3.adicionarJogador(new Jogador("André", 26, "Meio-campo"));
        equipe3.adicionarJogador(new Jogador("Felipe", 22, "Atacante"));

        campeonato.listarEquipes();

        campeonato.consultarJogadoresEquipe("Leões FC");

        campeonato.consultarQuantidadeJogadoresEquipes();
    }
}