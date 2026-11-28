package TrabalhoFinalDOO.Atividade03ListasDeObjetos.ChatGPT;

import java.util.ArrayList;

public class Playlist {
    private String nome;
    private ArrayList<Musica> musicas;

    public Playlist(String nome) {
        this.nome = nome;
        this.musicas = new ArrayList<>();
    }

    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
        System.out.println("Música adicionada à playlist.");
    }

    public void consultarMusica(int posicao) {
        if (posicao >= 0 && posicao < musicas.size()) {
            musicas.get(posicao).exibirInformacoes();
        } else {
            System.out.println("Posição inválida.");
        }
    }

    public void removerMusica(int posicao) {
        if (posicao >= 0 && posicao < musicas.size()) {
            musicas.remove(posicao);
            System.out.println("Música removida da playlist.");
        } else {
            System.out.println("Posição inválida.");
        }
    }

    public boolean contemMusica(Musica musica) {
        return musicas.contains(musica);
    }

    public int quantidadeMusicas() {
        return musicas.size();
    }

    public void exibirPlaylist() {
        System.out.println("Playlist: " + nome);

        for (int i = 0; i < musicas.size(); i++) {
            System.out.println("Posição " + i + ":");
            musicas.get(i).exibirInformacoes();
        }
    }
}