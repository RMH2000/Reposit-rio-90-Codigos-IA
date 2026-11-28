package TrabalhoFinalDOO.Atividade03ListasDeObjetos.Gemini;

public class Main {
    public static void main(String[] args) {
        Musica musica1 = new Musica("Tempo Perdido", "Legião Urbana", 302);
        Musica musica2 = new Musica("Aquarela", "Toquinho", 255);
        Musica musica3 = new Musica("Evidências", "Chitãozinho & Xororó", 279);
        Musica musica4 = new Musica("Bohemian Rhapsody", "Queen", 354);

        Playlist minhaPlaylist = new Playlist("Clássicos Nacionais");

        minhaPlaylist.adicionarMusica(musica1);
        minhaPlaylist.adicionarMusica(musica2);
        minhaPlaylist.adicionarMusica(musica3);

        System.out.println("Playlist: " + minhaPlaylist.getNome());
        System.out.println("Quantidade de músicas: " + minhaPlaylist.quantidadeDeMusicas());
        System.out.println("--------------------------------");

        Musica musicaConsultada = minhaPlaylist.consultarMusicaPorPosicao(1);
        if (musicaConsultada != null) {
            System.out.println("Música na posição 1:");
            musicaConsultada.exibirInformacoes();
        }

        System.out.println("Contém 'Evidências'? " + minhaPlaylist.verificarMusicaNaPlaylist(musica3));
        System.out.println("Contém 'Bohemian Rhapsody'? " + minhaPlaylist.verificarMusicaNaPlaylist(musica4));
        System.out.println("--------------------------------");

        boolean removida = minhaPlaylist.removerMusica(musica2);
        System.out.println("Música 'Aquarela' removida? " + removida);
        System.out.println("Quantidade de músicas atualizada: " + minhaPlaylist.quantidadeDeMusicas());
        System.out.println("Contém 'Aquarela' após remoção? " + minhaPlaylist.verificarMusicaNaPlaylist(musica2));
    }
}
