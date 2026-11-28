package TrabalhoFinalDOO.Atividade03ListasDeObjetos.ChatGPT;

public class Main {
    public static void main(String[] args) {

        Musica musica1 = new Musica("Blinding Lights", "The Weeknd", 200);
        Musica musica2 = new Musica("Numb", "Linkin Park", 187);
        Musica musica3 = new Musica("Billie Jean", "Michael Jackson", 294);

        Playlist playlist = new Playlist("Minhas Favoritas");

        // Adicionar músicas
        playlist.adicionarMusica(musica1);
        playlist.adicionarMusica(musica2);
        playlist.adicionarMusica(musica3);

        // Exibir playlist
        playlist.exibirPlaylist();

        // Consultar música pela posição
        System.out.println("\nConsultando música na posição 1:");
        playlist.consultarMusica(1);

        // Verificar se uma música pertence à playlist
        System.out.println("\nA música Numb pertence à playlist? "
                + playlist.contemMusica(musica2));

        // Informar quantidade de músicas
        System.out.println("Quantidade de músicas: "
                + playlist.quantidadeMusicas());

        // Remover música
        System.out.println("\nRemovendo música na posição 0:");
        playlist.removerMusica(0);

        // Exibir playlist atualizada
        playlist.exibirPlaylist();

        System.out.println("Quantidade final de músicas: "
                + playlist.quantidadeMusicas());
    }
}
