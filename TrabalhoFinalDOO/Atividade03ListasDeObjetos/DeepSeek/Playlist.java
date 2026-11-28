package TrabalhoFinalDOO.Atividade03ListasDeObjetos.DeepSeek;

// Arquivo: Playlist.java

import java.util.ArrayList;

public class Playlist {
    private String nome;
    private ArrayList<Musica> musicas;

    public Playlist(String nome) {
        this.nome = nome;
        this.musicas = new ArrayList<Musica>();
    }

    public String getNome() {
        return nome;
    }

    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
        System.out.println("Música \"" + musica.getTitulo() + "\" adicionada à playlist.");
    }

    public Musica consultarMusica(int posicao) {
        if (posicao >= 0 && posicao < musicas.size()) {
            return musicas.get(posicao);
        }

        System.out.println("Posição inválida: " + posicao);
        return null;
    }

    public boolean removerMusica(Musica musica) {
        int indice = buscarIndice(musica);

        if (indice != -1) {
            musicas.remove(indice);
            System.out.println("Música \"" + musica.getTitulo() + "\" removida da playlist.");
            return true;
        }

        System.out.println("Música \"" + musica.getTitulo() + "\" não encontrada para remoção.");
        return false;
    }

    public boolean pertence(Musica musica) {
        return buscarIndice(musica) != -1;
    }

    public int quantidadeDeMusicas() {
        return musicas.size();
    }

    public void exibirPlaylist() {
        System.out.println("Playlist: " + nome);
        System.out.println("Quantidade de músicas: " + quantidadeDeMusicas());
        System.out.println();

        for (int i = 0; i < musicas.size(); i++) {
            System.out.println("Posição " + i + ":");
            musicas.get(i).exibirInformacoes();
        }

        System.out.println("-----------------------------------");
    }

    private int buscarIndice(Musica musica) {
        for (int i = 0; i < musicas.size(); i++) {
            Musica atual = musicas.get(i);

            if (atual.getTitulo().equals(musica.getTitulo())
                    && atual.getArtista().equals(musica.getArtista())) {
                return i;
            }
        }

        return -1;
    }
}
