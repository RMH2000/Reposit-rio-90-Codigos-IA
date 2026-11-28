package TrabalhoFinalDOO.Atividade03ListasDeObjetos.Gemini;

import java.util.ArrayList;

public class Playlist {
    private String nome;
    private ArrayList<Musica> musicas;

    public Playlist(String nome) {
        this.nome = nome;
        this.musicas = new ArrayList<>();
    }

    public void adicionarMusica(Musica musica) {
        this.musicas.add(musica);
    }

    public Musica consultarMusicaPorPosicao(int posicao) {
        if (posicao >= 0 && posicao < this.musicas.size()) {
            return this.musicas.get(posicao);
        }
        return null;
    }

    public boolean removerMusica(Musica musica) {
        return this.musicas.remove(musica);
    }

    public boolean verificarMusicaNaPlaylist(Musica musica) {
        return this.musicas.contains(musica);
    }

    public int quantidadeDeMusicas() {
        return this.musicas.size();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Musica> getMusicas() {
        return musicas;
    }
}