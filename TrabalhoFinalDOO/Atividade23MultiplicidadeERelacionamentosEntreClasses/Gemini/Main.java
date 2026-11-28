package TrabalhoFinalDOO.Atividade23MultiplicidadeERelacionamentosEntreClasses.Gemini;

public class Main {
    public static void main(String[] args) {
        Campeonato campeonato = new Campeonato("Copa Regional Universitária");

        Equipe equipe1 = new Equipe("Atlético Sistemas", "Belo Horizonte");
        Equipe equipe2 = new Equipe("União Engenharia", "Manhuaçu");
        Equipe equipe3 = new Equipe("Real Computação", "Viçosa");

        campeonato.cadastrarEquipe(equipe1);
        campeonato.cadastrarEquipe(equipe2);
        campeonato.cadastrarEquipe(equipe3);

        equipe1.adicionarJogador(new Jogador("Lucas Silva", 20, "Goleiro"));
        equipe1.adicionarJogador(new Jogador("Mateus Oliveira", 21, "Zagueiro"));
        equipe1.adicionarJogador(new Jogador("Gabriel Costa", 19, "Atacante"));

        equipe2.adicionarJogador(new Jogador("Pedro Santos", 22, "Meio-campista"));
        equipe2.adicionarJogador(new Jogador("Rafael Almeida", 20, "Lateral"));

        equipe3.adicionarJogador(new Jogador("João Pereira", 23, "Atacante"));

        campeonato.listarEquipesParticipantes();
        campeonato.consultarQuantidadeJogadoresPorEquipe();

        equipe1.consultarJogadores();
        equipe2.consultarJogadores();
        equipe3.consultarJogadores();
    }
}